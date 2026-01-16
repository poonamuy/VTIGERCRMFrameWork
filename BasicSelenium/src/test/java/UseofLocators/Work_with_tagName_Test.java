package UseofLocators;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Work_with_tagName_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
	     WebDriver driver=new ChromeDriver();
	     driver.get("https://demowebshop.tricentis.com/");
	     driver.manage().window().maximize();
	     Thread.sleep(2000);
	      
WebElement subscribe= driver.findElement(By.name("NewsletterEmail")); 
	//WebElement subscribe=driver.findElement(By.tagName("input"));
//by sing name . we have multiple tagname as input so it will return 1st webelement use name or id
subscribe.sendKeys("poo@123");
Thread.sleep(2000);
driver.close();

	}

}
