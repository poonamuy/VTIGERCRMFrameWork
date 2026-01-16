package Work_with_TakeScreenShot_Test;

import org.openqa.selenium.io.FileHandler;
import java.time.Duration;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.devtools.v136.page.model.Screenshot;

public class Work_with_TakeScreenShot_Test {

	public static void main(String[] args) throws IOException {

		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 driver.get("https://demowebshop.tricentis.com/");
		  
		 //Typecasting capabilities of takescreenshot interface to driver instance 
		 
		 TakesScreenshot ts=(TakesScreenshot)driver;
		 
		 // Temporary location 
		File srcfile= ts.getScreenshotAs(OutputType.FILE);
		 
		
		 //Destination File
		 File destfile=new File("./ScreenShots/Home.png");
   
		 FileHandler.copy(srcfile,destfile);
		 
		WebElement search=driver.findElement(By.id("small-searchterms"));
  
		search.sendKeys("mobiles&Computer");
		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./ScreenShots/Search.png");
		FileHandler.copy(src, dest);
		
        driver.close();
	}
}
