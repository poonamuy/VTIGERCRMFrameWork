package Work_with_auto_suggestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestions_Test {

	
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.flipkart.com/");
			driver.manage().window().maximize();
			driver.findElement(By.name("q")).sendKeys("puma");
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//span[contains(text(),puma)])[2]")).click();

		}

	

	}

