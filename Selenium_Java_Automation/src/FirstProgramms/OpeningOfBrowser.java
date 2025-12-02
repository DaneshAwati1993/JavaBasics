package FirstProgramms;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;


public class OpeningOfBrowser {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		
		//2 Open URL
		
		driver.get("https://www.flipkart.com/");
		
		//3 get title of the page
		
		String act_title=driver.getTitle();
		
		if(act_title.equals("Onlin Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!"))
				{
			System.out.println("Test Passed");
				}
		else
		{
			System.out.println("Test Failed");
		}
		
		

	}

}
