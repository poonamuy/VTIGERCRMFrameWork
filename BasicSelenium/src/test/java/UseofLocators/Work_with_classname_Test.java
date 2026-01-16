package UseofLocators;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Work_with_classname_Test {

	public static void main(String[] args) throws InterruptedException {
		
 WebDriver driver=new ChromeDriver();
 driver.get("https://demowebshop.tricentis.com/");
 driver.manage().window().maximize();
 Thread.sleep(2000);
 //WebElement subscribe=driver.findElement(By.id("newsletter-email"));
 WebElement search=driver.findElement(By.className("search-box-text"));

 search.sendKeys("abcd");
 Thread.sleep(2000);
 driver.close();
 	}

}
