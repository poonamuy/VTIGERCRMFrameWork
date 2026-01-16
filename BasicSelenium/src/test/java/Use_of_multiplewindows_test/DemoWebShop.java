package Use_of_multiplewindows_test;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
 
		WebDriver driver=new  ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		 String parentwindow=driver.getWindowHandle();
		 //in demowebshop click on facebook  and navigate to facebook
		 driver.findElement(By.linkText("Facebook")).click();
		 
		 Set<String> childwindow=driver.getWindowHandles();
		 
		 for(String window  :childwindow)
		 {
			 driver.switchTo().window(window);
			 if(driver.getTitle().contains(("Facebook")))
			 {
				 Thread.sleep(2000);
				 driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("abcd");
				 Thread.sleep(2000);
                 driver.close();
                 


			 }
					 
					 
		 }
		 // switch back to parent window demowebshop 
		 driver.switchTo().window(parentwindow);
		 Thread.sleep(2000);
		 //enter the text mobiles in search text field
		 driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		 //click on submit button 
		 driver.findElement(By.xpath("//input[@type='submit']")).click();
		 Thread.sleep(2000);
		 driver.close();
	}

}
