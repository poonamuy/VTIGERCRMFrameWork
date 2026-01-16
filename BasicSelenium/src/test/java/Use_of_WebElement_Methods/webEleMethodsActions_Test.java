package Use_of_WebElement_Methods;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class webEleMethodsActions_Test {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver  =new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
     // using WebElement methods 1.Actions - click() ,sendKeys(), clear() ,submit()
	//entering text into the search text field.	
     //driver.findElement(By.id("small-searchterms")).sendKeys("computer");
	
	Thread.sleep(2000);
	//clear the entered text form the search textfield
	
	driver.findElement(By.id("small-searchterms")).clear();
	
    driver.findElement(By.id("small-searchterms")).sendKeys("hiiiii");
	Thread.sleep(2000);
	driver.findElement(By.id("small-searchterms")).submit();
	//After entering text submit on search button  
	
	driver.findElement(By.xpath("(//span[@class='cart-label'])[1]")).click();
	
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@type='submit']")).submit();
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//a[@class='ico-login']")).click();
	Thread.sleep(2000);
	
	driver.close();
	
}

}
