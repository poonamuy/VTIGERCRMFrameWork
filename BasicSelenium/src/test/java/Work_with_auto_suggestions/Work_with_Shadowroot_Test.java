package Work_with_auto_suggestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Work_with_Shadowroot_Test {

	public static void main(String[] args) {
		
	
	  WebDriver driver=new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	  
	  driver.findElement(By.xpath("//section[contains(text(),'Shadow')]"));
	
	}

}
