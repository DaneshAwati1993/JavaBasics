package Day_38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessTesting {

	public static void main(String[] args) {
		
		ChromeOptions Options=new ChromeOptions();
		Options.addArguments("--headless=new");	//Settings for the headless mode of execution

		WebDriver driver=new ChromeDriver(Options);		//pass the Options to run as headless testing
		
		driver.get("https://en.wikipedia.org/wiki/Time_zone");
	
		String act_title=driver.getTitle();
		
		System.out.println("Title of the webpage : "+act_title);
		
		if(act_title.equals("Time zone - Wikipedia"))
		{
			System.out.println("Test is Passed");
		}
		else 
		{
			System.out.println("Test is Failed");
		}

		driver.quit();
	}

}
