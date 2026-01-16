package Use_of_Action_Class_test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Work_with_Action_class_test {

	public static void main(String[] args) throws InterruptedException { 
		
		
WebDriver driver=new ChromeDriver(); //launch the browser 

driver.manage().window().maximize(); //maximize the window
Thread.sleep(2000);  //wait for 2 seconds

driver.get("https://demowebshop.tricentis.com/");

// locate the element Computer by using xpath
WebElement computers=driver.findElement(By.xpath("(//a[contains(text(),'Computers')])[1]"));
// create a object of  Actions class
Actions action=new Actions(driver);

// move to element computers
action.moveToElement(computers).build().perform();

 WebElement desktop  =driver.findElement(By.xpath(("(//a[contains(text(),'Desktops')])[1]")));
 action.moveToElement(desktop).click().build().perform();
 driver.close();
	}
}
