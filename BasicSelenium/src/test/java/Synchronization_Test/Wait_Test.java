package Synchronization_Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Wait_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demowebshop.tricentis.com/");
Thread.sleep(2000);
driver.findElement(By.id("small-searchterms")).sendKeys("laptops");
driver.findElement(By.xpath("//input[@type='submit']")).click();
Thread.sleep(2000);
driver.quit();


	}

}
