package Synchronization_Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.service.DriverCommandExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement search=driver.findElement(By.id("small-searchterms"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(search));
		driver.findElement(By.id("small-searchterms")).sendKeys("aabbccddd");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		//Thread.sleep(2000);
		WebElement searchpage=driver.findElement(By.xpath("//h1[text()='Search']"));
		
		//Synchronization point for search text 
	
		wait.until(ExpectedConditions.visibilityOfAllElements(searchpage));
		driver.quit();
		
		
		
	}

}
