package Use_of_multiplewindows_test;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleMultipleBrowsers_Test {

	public static void main(String[] args) throws InterruptedException {
       WebDriver driver=new ChromeDriver();
       driver.get("https://demowebshop.tricentis.com/");
       driver.manage().window().maximize();
      String parentwindow = driver.getWindowHandle();
      driver.findElement(By.linkText("Facebook")).click();
      Thread.sleep(2000);
      Set<String> child = driver.getWindowHandles();
      for(String window:child)
      {
    	  driver.switchTo().window(window);
    	  if(driver.getTitle().contains("Facebook"))
    			  {
    		  driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("poo@gmail.com");
    		  driver.close();
    			  }
      }
    	  driver.switchTo().window(parentwindow);
    	  Thread.sleep(2000);
    	  driver.findElement(By.id("small-searchterms")).sendKeys("kurtas");
    	  driver.findElement(By.xpath("//input[@type='submit']")).click();
    	  driver.close();
      }

	

}

	