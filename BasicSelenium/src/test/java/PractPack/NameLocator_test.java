package PractPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameLocator_test {

	public static void main(String[] args) throws InterruptedException {
			
			
		       WebDriver driver=new ChromeDriver();
		       driver.manage().window().maximize();
		       driver.get("https://www.facebook.com/");
		       driver.findElement(By.name("email")).sendKeys("admin");
		       driver.findElement(By.name("pass")).sendKeys("abc123");
		       driver.findElement(By.name("login")).click();
		       Thread.sleep(2000);
		       

	}

}
