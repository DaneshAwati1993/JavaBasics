package Day_36;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.amazon.in/");
		
		driver.switchTo().newWindow(WindowType.TAB);		//Opens in New Tab
		
		driver.get("https://text-compare.com/");
		
		driver.switchTo().newWindow(WindowType.WINDOW);		//Opens in New Window
		
		driver.get("https://www.flipkart.com/");
		
		
	}

}
