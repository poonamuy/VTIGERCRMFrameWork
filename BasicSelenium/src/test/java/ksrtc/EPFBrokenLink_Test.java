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

public class EPFBrokenLink_Test {

	public static void main(String[] args) throws URISyntaxException, IOException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.epfindia.gov.in/site_en/index.php");
driver.manage().window().maximize();

//Get all links
List<WebElement>   epflinks=driver.findElements(By.xpath("//a"));
System.out.println(epflinks.size());

// Get Attribute of links
 
for(WebElement  pflink:epflinks)
{
  String newpflink=pflink.getAttribute("href");
  
  URL url=new URI(newpflink).toURL();
	
//Check connection
  HttpURLConnection conn=(HttpURLConnection) url.openConnection(); 
  int statuscode=conn.getResponseCode();
	 if(statuscode>=400 && url!=null)
	 {
		 System.out.println("broken link"  + newpflink+" " +statuscode);
	 }
	 else
	 {
		 System.out.println( newpflink  +"is not broken");
	 }
  
  
  
}

driver.close();
	}

}
