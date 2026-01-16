package Use_of_Action_Class_test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Work_with_double_click1_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver =new ChromeDriver();
driver.get("https://demowebshop.tricentis.com/");
driver.manage().window().maximize();
Thread.sleep(2000);

//click on the computers
driver.findElement(By.xpath("(//a[contains(text(),'Computers')])[1]")).click();

//locate the element desktop by xpath store in a reference variable 
   WebElement desktop= driver.findElement(By.xpath("(//a[contains(text(),'Desktops')])[2]"));
   
   //Create an object of Actions class  
Actions action =new Actions(driver);


//double click on desktop mouse action
action.doubleClick(desktop);  
		
	}

}
