package Use_of_FindElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Work_with_radiobutton_test {

	public static void main(String[] args) throws InterruptedException {
		
		
WebDriver driver =new ChromeDriver();
driver.get("https://demowebshop.tricentis.com/");
driver.manage().window().maximize();
Thread.sleep(2000);
List<WebElement>  radio_button=driver.findElements(By.xpath("//input[@type='radio']"));

for(WebElement  element:radio_button)
{
 element.click();
 //System.out.println(element.isSelected());
 System.out.println(element.getText());
 // System.out.println();
}

driver.close();
	}

}
