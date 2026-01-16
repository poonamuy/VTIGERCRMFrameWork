package UseofLocators;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Work_with_LinkText_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
                
	WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	    driver.findElement(By.linkText("Wishlist")).click(); //by using linktext locator  click on Wishlist link
	    driver.findElement(By.className("ico-register")).click();  //by  using classname  search 
	    
	    
		
	}

}
