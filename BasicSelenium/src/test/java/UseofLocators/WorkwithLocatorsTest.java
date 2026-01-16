package UseofLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkwithLocatorsTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
                   WebDriver driver=new ChromeDriver();  //launch browser
                   driver.get("https://demowebshop.tricentis.com/");  //fetch the url
                   driver.manage().window().maximize();  //maximize the browser
                   Thread.sleep(2000);
                   WebElement search=driver.findElement(By.name("q"));  //search for search textfield by using name locator
                   search.sendKeys("smartphones"); //enter  smartphones into search textfield 
                   driver.quit();
	}

}
