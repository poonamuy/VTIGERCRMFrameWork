package UseofXpath;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Work_with_xpath_Test {

	public static void main(String[] args) throws InterruptedException {
     
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		//Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("mobiles"); //entering text into search text field by using xpath 
		
		driver.findElement(By.xpath("//input[@type='submit']")).click(); //Click on Submit button using submit 
		
		
		 
		driver.findElement(By.xpath("(//span[@class='cart-label'])[1]")).click();
		Thread.sleep(2000);
		
		driver.close();
		  
	}

}
