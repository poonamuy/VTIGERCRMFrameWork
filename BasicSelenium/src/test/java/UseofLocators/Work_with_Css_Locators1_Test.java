package UseofLocators;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class Work_with_Css_Locators1_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
                   WebDriver driver =new ChromeDriver();
                   driver.get("https://demowebshop.tricentis.com/");
                   driver.manage().window().maximize();
                   Thread.sleep(2000);
                   driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("smartphones"); // using id(#) enter text into search textfield
        driver.findElement(By.cssSelector(".button-1.search-box-button")).click();  //using class(.) click on search button 
        Thread.sleep(2000);
        driver.findElement(By.cssSelector(".cart-label")).click();   //CLick on Cart option
        Thread.sleep(2000);
        driver.navigate().back();
        driver.navigate().back();
        driver.findElement(By.cssSelector("#pollanswers-1")).click(); //Select Excellent radio button using #(id) css selector
        Thread.sleep(2000);
        driver.close();
		
		
		
	} 

}
