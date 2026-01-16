package intro;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;
public class LaunchBrowser_Test {

	public static void main(String[] args) throws InterruptedException {
	
WebDriver driver	=new ChromeDriver();//launch empty Chrome Browser

//WebDriver driver	=new FirefoxDriver(); // to launch empty firefox browser 

//WebDriver driver= new EdgeDriver(); //to launch empty Edge browser

driver.get("https://www.google.com");


String title=driver.getTitle();
System.out.println(title); 

 //Thread.sleep(2000);
String url= driver.getCurrentUrl(); //fetch the current url & return type is string 
System.out.println(url);
//String pagesource=driver.getPageSource(); // it will fetch the source code of the webpage & return type is string
//System.out.println(pagesource);

driver.manage().window().maximize();
//Thread.sleep(2000);

//driver.manage().window().minimize();
//Thread.sleep(2000);

driver.navigate().to("https://flowcv.com/"); //navigates to flowcv.com
Thread.sleep(2000);

driver.navigate().back();
Thread.sleep(2000);

driver.navigate().forward();
//driver.manage().window().minimize();
Thread.sleep(2000);

driver.navigate().refresh();
driver.close();

	}

}