package Use_of_Action_Class_test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Work_with_Double_click_Test {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/");
	     
	   //Create object of Action class
	     Actions action=new Actions(driver);  
	     
	   //locate search text field
	  WebElement text = driver.findElement(By.id("small-searchterms"));  
	  
	//click on search text & enter text in it 
	    action.moveToElement(text).click().sendKeys("poomobile").perform(); 
	  
	    //key up & key down 
	    action.keyDown(Keys.SHIFT).sendKeys("urvismart").keyUp(Keys.SHIFT).perform(); 
	    
	   // driver.get("C:\\Users\\Admin\\OneDrive\\Desktop\\TP\\BasicSelenium");
      // WebElement note=driver.findElement(By.id("C:\\Users\\Admin\\OneDrive\\Desktop\\TP\\BasicSelenium"));
        //action.contextClick(note);
	


driver.close();
	}

}
