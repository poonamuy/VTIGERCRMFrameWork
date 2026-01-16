package Use_of_FindElements;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class work_with_Findelements_test {

	public static void main(String[] args) throws InterruptedException {
		
	            WebDriver driver =new ChromeDriver();
	            driver.get("https://demowebshop.tricentis.com/");
	            driver.manage().window().maximize();
	            Thread.sleep(2000);
   List<WebElement>  links =driver.findElements(By.xpath("//a"));
    
   for(int i =0;i<=links.size()-1;i++)
   {
	 String   linktext=links.get(i).getText();
	 System.out.println(linktext);
	 System.out.println(i);
	 //System.out.println(links.get(i));
   }
	            
	driver.close();            

	}

}
