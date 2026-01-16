package PractPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName_Test {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://www.netflix.com/in/");
	       driver.findElement(By.name("email")).sendKeys("helloadmin");
	       Thread.sleep(2000);
	       driver.close();

	}

}
