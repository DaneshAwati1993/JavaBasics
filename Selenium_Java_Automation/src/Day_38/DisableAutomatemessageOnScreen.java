package Day_38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableAutomatemessageOnScreen {

	public static void main(String[] args) {
		
		ChromeOptions Options=new ChromeOptions();
		Options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"}).setAcceptInsecureCerts(true);	//Accept ssl error accept

		WebDriver driver=new ChromeDriver(Options);		//pass the Options to run as headless testing
		
		driver.get("https://expired.badssl.com/");
		
		System.out.println("Title of the page : "+driver.getTitle());
	}

}
