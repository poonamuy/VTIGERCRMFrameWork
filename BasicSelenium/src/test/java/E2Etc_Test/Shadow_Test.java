package E2Etc_Test;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shadow_Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("chrome://settings/");
// Find the shadow host 
SearchContext  ele =driver.findElement(By.xpath("//settings-ui[1]")).getShadowRoot();
//nested shadow find 1st shadow element
SearchContext ele1 =ele.findElement(By.cssSelector("cr-toolbar[id='toolbar']")).getShadowRoot();
//find 2nd shadow element 
SearchContext ele2= ele1.findElement(By.cssSelector("cr-toolbar-search-field[label='Search settings']")).getShadowRoot();
//find the element where we need to pass the data 
ele2.findElement(By.cssSelector("input[id='searchInput']")).sendKeys("finallydone");
     
		
	}

}
