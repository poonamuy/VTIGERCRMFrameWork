package Use_of_WebElement_Methods;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Use_of_web_elements_Verification_test {

	public static void main(String[] args) throws InterruptedException {

WebDriver driver=new ChromeDriver();
driver.get("https://demowebshop.tricentis.com/");
driver.manage().window().maximize();
Thread.sleep(2000);
		
//using Verification methods like isDisplayed(),isEnabled() & isSelected()
//  search textfield   isDisplayed if true then enter text into it
	if( driver.findElement(By.id("small-searchterms")).isDisplayed())
	{
		System.out.println(driver.findElement(By.id("small-searchterms")).isDisplayed());
		driver.findElement(By.id("small-searchterms")).sendKeys("books");
	}
	// check whether search button is enabled or not if true then click
	if(driver.findElement(By.xpath("//input[@type='submit']")).isEnabled())
	{
		driver.findElement(By.xpath("//input[@type='submit']")).click();
	}
	
	driver.findElement(By.id("pollanswers-1")).click();
  if(driver.findElement(By.id("pollanswers-1")).isSelected());
	{
		System.out.println("Button selected");;
	}
	
  Thread.sleep(2000);
  driver.close();
	}

}
