package Use_of_SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Work_with_SelectClass_Test {

	// Select class using methods like selectBYIndex() ,selectByVisibleText(),selectByValue() 
	//It is used handle Drop Down 
	public static void main(String[] args) throws InterruptedException {
   
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	driver.findElement(By.xpath("(//a[contains(text(),'Books')])[1]")).click(); // locate books link  
	     
	WebElement sortby= driver.findElement(By.id("products-orderby")); // inspect sortby dropdown 

	//Create object for select class
		//Select obj=new Select(sortby);   
		//obj.selectByVisibleText("Name: A to Z");  // Name A to Z is selected in dropdown
		Thread.sleep(2000);
		//obj.selectByVisibleText("Price: Low to High"); 
		//obj.selectByIndex(5);
		
     // WebElement display =driver.findElement(By.id("products-pagesize"));  //find the display dropdown
     //Select obj1=new Select(display);  //Create object for select class
  //obj1.selectByIndex(2);  //Using selectByIndex  value 12 will be selected
  //Thread.sleep(1000);

   WebElement view=driver.findElement(By.id("products-viewmode"));  //locate Viewas dropdown 
		       Select obj2=new Select(view);  //
		       obj2.selectByIndex(1);   // List should be selected
		       Thread.sleep(1000);
		
		driver.close();
	}

}


