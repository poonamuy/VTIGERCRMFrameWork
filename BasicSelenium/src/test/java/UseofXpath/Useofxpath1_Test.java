package UseofXpath;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class Useofxpath1_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
 WebDriver driver= new ChromeDriver();
 driver.get("file:///C:/Users/Admin/OneDrive/Desktop/bs/Abc.html");
 driver.manage().window().maximize();
 Thread.sleep(2000);
 driver.findElement(By.xpath("//div[1]/input[1]")).sendKeys("poonam");
 
	}

}
