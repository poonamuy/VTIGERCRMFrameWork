package UseofXpath;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Work_with_xpath_html1_Test {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/Admin/OneDrive/Desktop/bs/Emp.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("Poonam");
	
		driver.findElement(By.xpath("//input[@name='EmployeeLastName']")).sendKeys("yalagi");
		
		Thread.sleep(2000);
		driver.close();
		
	}

}
