package UseofXpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Test 
{

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		//for cssSelector
		driver.findElement(By.cssSelector("input[value='Search store']")).sendKeys("books");
		//for ccsSelector with different syntax
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("kurtas");
		//relative xpath
		//driver.findElement(By.xpath("//a[@class='ico-register']")).click();
		//xpath by grouped index or indexing xpath
		driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("brr2@123");
		driver.findElement(By.xpath("//input[@id='pollanswers-1']")).click();
		
		//xpath by text()
		driver.findElement(By.xpath("//a[text()='Wishlist']")).click();
		
		//xpath by contains()
		driver.findElement(By.xpath("(//a[contains(text(),'Books')])[1]")).click();
		
		//by using follwing-sibling
		//driver.get("file:///C:/Users/Admin/OneDrive/Desktop/bs/xpath.html");
		//driver.findElement(By.xpath("//td[text()='Name']/../following-sibling::tr[2]/td[3] ")).click();
		
	}


	}


