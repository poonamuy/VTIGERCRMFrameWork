package Synchronization_Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Fluent_Wait_Test {

	public static void main(String[] args) {
		
		WebDriver driver=new  ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://demowebshop.tricentis.com/");
	    WebElement search = driver.findElement(By.id("small-searchterms"));
	
	    //Fluent wait 
	    
	     FluentWait wait = new FluentWait(driver);
	     
	     wait.pollingEvery(Duration.ofSeconds(1));
	     wait.withTimeout(Duration.ofSeconds(15));
	     wait.until(ExpectedConditions.elementToBeClickable(search));
	     driver.findElement(By.id("small-searchterms")).sendKeys("xyz");
	     driver.findElement(By.xpath("//input[@type='submit']")).click();
	        WebElement searchpage = driver.findElement(By.xpath("//h1[text()='Search']"));
	        wait.pollingEvery(Duration.ofSeconds(1));
		     wait.withTimeout(Duration.ofSeconds(15));
		     wait.until(ExpectedConditions.visibilityOf(searchpage));
		     driver.quit();
		     
	     
	}
	

}
