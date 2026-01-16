package UseofLocators;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class Work_with_css_Selector_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://demowebshop.tricentis.com/");
driver.manage().window().maximize();
Thread.sleep(2000);
//Css locator to enter text int search text field
driver.findElement(By.cssSelector("input[id='small-searchterms']")).sendKeys("smartphone");
//css locator to click on register link
Thread.sleep(1000);
//driver.findElement(By.cssSelector("a[class='ico-register']")).click();
Thread.sleep(2000);
driver.findElement(By.cssSelector("label[for='pollanswers-1']")).click();  // Select Excellent radio button 
Thread.sleep(2000);
driver.findElement(By.cssSelector("input[name='NewsletterEmail']")).sendKeys("urvi@ymail.com"); //Enter email in text field 
driver.findElement(By.cssSelector("input[class='button-1 newsletter-subscribe-button']")).click(); //Click on Subscribe button
Thread.sleep(2000);
driver.close();


	}

}
