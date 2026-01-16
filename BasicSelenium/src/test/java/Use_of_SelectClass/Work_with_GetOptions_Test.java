package Use_of_SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Work_with_GetOptions_Test {

	public static void main(String[] args) throws InterruptedException {
// to retrieve all options from the drop down 
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[contains(text(),'Books')])[1]")).click();
	WebElement sort	=driver.findElement(By.id("products-orderby"));
	
	Select sort1=new Select(sort);
	List<WebElement> opt=sort1.getOptions();
	for(WebElement values:opt)
	{
	System.out.println(values.getText());
		
	}
	
		
		driver.close();
	}

}
