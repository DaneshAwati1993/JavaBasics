package WebElements;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//get url() : Open the url on browser
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		//get title() : returns title of the page
		System.out.println("Title of the Page is :" +driver.getTitle());
		
		//get currenturl() : returns the current url of the page
		System.out.println("Current url of the Page is :" +driver.getCurrentUrl());
		
		//get pagesource() : return current page source
		//System.out.println("Current Page Source :" +driver.getPageSource());
		
		//get window handle : returns the ID of single browser window
		String window=driver.getWindowHandle();
		System.out.println("Browser windoe ID : " +window);
		
		//get window handle : returns the ID of single browser window
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Set<String> windows=driver.getWindowHandles();
		System.out.println("Browser windoe ID's : " +windows);
		
	}
	

}
