package E2Etc_Test;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultiple_Windows_Test {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		String parent=driver.getWindowHandle();
		driver.findElement(By.xpath("//img[@alt='Mobiles & Tablets']")).click();
		driver.findElement(By.xpath("//a[contains(text(),'Flipkart Stories')]")).click();
		driver.findElement(By.xpath("//img[@src='https://stories.flipkart.com/wp-content/themes/astra-child/images/close.png']")).click();
		driver.findElement(By.xpath("(//input[@type='search'])[1]")).sendKeys("annn");
		}
}
		
 
