package E2Etc_Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestion_Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.flipkart.com/");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
WebElement searchtext=driver.findElement(By.xpath("//input[@class='Pke_EE']"));
searchtext.sendKeys("mobiles");	
driver.findElement(By.xpath("//div[contains(text(),'vivo 5g mobile')]")).click();
	}

}
