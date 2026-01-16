package UseofLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Work_with_id_locator_test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
                        WebDriver driver =new ChromeDriver();
                        driver.get("https://demowebshop.tricentis.com/");
                        driver.manage().window().maximize();
                        Thread.sleep(2000);
                        
                      WebElement search  =driver.findElement(By.id("small-searchterms"));
                      search.sendKeys("iphone");
                      Thread.sleep(1000);
                      driver.close();
	}

}
