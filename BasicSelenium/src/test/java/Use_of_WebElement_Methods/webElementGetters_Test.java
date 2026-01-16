package Use_of_WebElement_Methods;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class webElementGetters_Test {

	public static void main(String[] args) throws InterruptedException {

		  WebDriver driver  =new ChromeDriver();
		  driver.get("https://demowebshop.tricentis.com/");
		  driver.manage().window().maximize();
		// used to get text of link  by using getText()   
		 String linktext= driver.findElement(By.linkText("Register")).getText();
		  System.out.println(linktext);
		  
		  driver.findElement(By.id("small-searchterms")).sendKeys("smartphones");
		  Thread.sleep(2000);
		  driver.findElement(By.xpath("//input[@type='submit']")).submit();
		  
		  Thread.sleep(2000);
		  //Displaying the value of Attribute of webelement by using getAttribute()
		  String subscribe =driver.findElement(By.id("newsletter-subscribe-button")).getAttribute("value");
		  System.out.println(subscribe);
		  
  
     String searchtext= driver.findElement(By.id("small-searchterms")).getAttribute("value");
     System.out.println(searchtext);
   driver.findElement(By.id("small-searchterms")).sendKeys("books");
    String searchfield= driver.findElement(By.id("small-searchterms")).getAttribute("value");
    System.out.println(searchfield);
     
    // to display colour of register link by using getter method getCssValue
   String regcolor= driver.findElement(By.linkText("Register")).getCssValue("color");
   System.out.println(regcolor);
    
   //to display font size of login link by using getter method getCssValue
    String loginfont= driver.findElement(By.linkText("Log in")).getCssValue("font-size");
    System.out.println(loginfont);
    
    Thread.sleep(2000);
	driver.close(); 
	}

}
