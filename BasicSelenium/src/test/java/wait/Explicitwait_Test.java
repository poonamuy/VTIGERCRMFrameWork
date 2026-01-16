package wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitwait_Test {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		 WebElement stext = driver.findElement(By.id("small-searchterms"));
		Thread.sleep(2000);
		
         WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
         wait.until(ExpectedConditions.elementToBeClickable(stext));
         driver.findElement(By.id("small-searchterms")).sendKeys("computers");
         driver.findElement(By.xpath("//input[@type='submit']")).click();
	}

}


