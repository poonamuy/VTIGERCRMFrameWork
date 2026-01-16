package E2Etc_Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class RedBus_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
  
     driver.get("https://www.redbus.in/");
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
     driver.findElement(By.xpath("//div[contains(text(),'From')]")).click();
     driver.findElement(By.xpath("//div[contains(text(),'Bangalore')]")).click();
     //driver.findElement(By.xpath("//div[contains(text(),'Chennai')]")).click();
     
driver.findElement(By.xpath("//div[contains(text(),'Hyderabad')]")).click();
driver.findElement(By.xpath("//div[@aria-label='Select Date of Journey. Current date: 02 Dec, 2025']")).click();
driver.findElement(By.xpath("//span[text()='18']")).click();
//driver.findElement(By.xpath("//div[contains(text(),'03 Dec')]")).click();

	
	}

}
