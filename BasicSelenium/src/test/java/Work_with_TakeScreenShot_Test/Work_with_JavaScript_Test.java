package Work_with_TakeScreenShot_Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Work_with_JavaScript_Test {
	
	public static void main(String[] args) throws InterruptedException
	{
		
	
	WebDriver driver=new ChromeDriver();

	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	
	//Typecasting of JavaScript Executor with driver instance
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("document.getElementById('small-searchterms').value='mobiles'");
	

	WebElement searchbtn=driver.findElement(By.xpath("//input[@type='submit']"));
	
	
	
	js.executeScript("arguments[0].click()",searchbtn);
	
	Thread.sleep(2000);
	driver.close();
	
}

}
