package PractPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssselector_test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://www.facebook.com/");
	       driver.findElement(By.cssSelector(".inputtext_55r1"
	       		+ "_6luy")).sendKeys("dddiiiii");
	       driver.findElement(By.cssSelector("#input")).sendKeys("abc111");
	}

}
