package ksrtc;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_Links_Test {

	public static void main(String[] args) throws InterruptedException, URISyntaxException, IOException {
     
		WebDriver driver=new ChromeDriver();

		driver.get("http://49.249.28.218:8888/");
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		// Get all Links
		List<WebElement> links=driver.findElements(By.xpath("//a"));
		System.out.println(links.size());
		
		//Attribute of Links
		
		for(WebElement eachlink:links)
		{
           String link=eachlink.getAttribute("href");
		
		URL url=new URI(link).toURL();
		
		//Check connection
		
		HttpURLConnection conn=(HttpURLConnection) url.openConnection();
		 int statuscode=conn.getResponseCode();
		 if(statuscode>=400 && url!=null)
		 {
			 System.out.println("broken link"  + link+" " +statuscode);
		 }
		 else
		 {
			 System.out.println( link  +"is not broken");
		 }
		
		
		}
		
		
		
     
     driver.close();
	}

}
