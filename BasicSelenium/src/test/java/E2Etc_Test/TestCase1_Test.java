package E2Etc_Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class TestCase1_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stubWeb
WebDriver driver=new ChromeDriver();  //launch the browser
driver.get("https://demowebshop.tricentis.com/"); //navigate to webshop
driver.manage().window().maximize();
Thread.sleep(2000);
driver.findElement(By.linkText("Register")).click();
driver.findElement(By.id("gender-female")).click();
WebElement FN=driver.findElement(By.id("FirstName"));
FN.sendKeys("poonam");
driver.findElement(By.id("LastName")).sendKeys("urvi");
driver.findElement(By.name("Email")).sendKeys("poo1@gmail.com");
driver.findElement(By.id("Password")).sendKeys("po1223");
driver.findElement(By.id("ConfirmPassword")).sendKeys("po1223");
driver.findElement(By.name("register-button")).click();
Thread.sleep(2000);
driver.close();
}
}
