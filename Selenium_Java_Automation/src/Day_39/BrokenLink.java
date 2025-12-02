package Day_39;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//1. Link href='https://xyz.com'
//2. 'https://xyz.com' ---- server  ---- status code.
//3. status code <400 ---- not a broken link.
  // status code >=400 ---- broken link.

public class BrokenLink {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://www.deadlinkcity.com/");
		
		//list all the links from the webpage : 
		
		List <WebElement> Links=driver.findElements(By.tagName("a"));
		
		System.out.println("No. of Links in the webpage : "+Links.size());
		
		int noOfBrokenLinks=0;
		
		for (WebElement lk:Links)
		{
			String hrefattvalue=lk.getAttribute("href");
			if (hrefattvalue==null || hrefattvalue.isEmpty())
			{
				System.out.println("hrefattvalue is null or empty not possible to capture the link");
				continue;
			}
			try
			{
				//hit URL to server : 
				URL linkURL=new URL(hrefattvalue);		//converted href string value to URL format
				HttpURLConnection conn=(HttpURLConnection)linkURL.openConnection();	//Open connection to server
				conn.connect();		//Connect to server 
			
				if (conn.getResponseCode()>=400)
				{
					System.out.println(hrefattvalue+"====>   Broken Link");
					noOfBrokenLinks++;
				}
				else
				{
					System.out.println(hrefattvalue+"====>   Not a Broken Link");
				}
			}
			catch(Exception e)
			{
			}
			
			
			}
		
			System.out.println("Number of Broken Links : "+noOfBrokenLinks);
			
		driver.quit();

	}

}
