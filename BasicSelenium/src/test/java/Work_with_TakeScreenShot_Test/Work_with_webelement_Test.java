package Work_with_TakeScreenShot_Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Work_with_webelement_Test {

	//Taking screenshot of a webelement
	public static void main(String[] args) throws IOException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement search=driver.findElement(By.id("small-searchterms"));
		search.sendKeys("desktop");
		
		 
		TakesScreenshot ts=(TakesScreenshot)driver;
		File srcfile=search.getScreenshotAs(OutputType.FILE);
		
	File 	destfile=new File("./ScreenShots/Search.png");
	FileHandler.copy(srcfile, destfile);
	System.out.println("Screenshot on webelement was successful");
	
	
	WebElement button= driver.findElement(By.xpath("//input[@type='submit']"));
	
	File src=button.getScreenshotAs(OutputType.FILE);
	File dest=new File("./ScreenShots/Button.png");
	FileHandler.copy(src, dest);
	System.out.println("Button screenshot taken successfully");
		
	driver.close();
	
		
}

}
