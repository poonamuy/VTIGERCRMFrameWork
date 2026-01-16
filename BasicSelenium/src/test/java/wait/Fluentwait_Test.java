package wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Fluentwait_Test {
	

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		 WebElement stext = driver.findElement(By.id("small-searchterms"));
		 FluentWait wait=new FluentWait(driver);
		 wait.pollingEvery(Duration.ofSeconds(1));
		 wait.withTimeout(Duration.ofSeconds(15));
		 wait.until(ExpectedConditions.visibilityOf(stext));
		 driver.findElement(By.id("small-searchterms")).sendKeys("computers");
         driver.findElement(By.xpath("//input[@type='submit']")).click();

	}

}

