package Day_37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingBarActions {

	private static final WindowType WindowType = null;
	private static final String Window = null;

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		//ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		//1. ScrollDown page by pixle value
		
		//js.executeScript("window.scrollBy(0,3000)","");
		//System.out.println(js.executeScript("return window.pageYOffset;"));
		
		/*
		//2. ScrollDown page still element visible
		
		WebElement element=driver.findElement(By.xpath("//h2[normalize-space()='Visitors']"));
		
		js.executeScript("arguments[0].scrollIntoView();",element);
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://en.wikipedia.org/wiki/Time_zone");
		
		WebElement element2=driver.findElement(By.xpath("//h4[@id='Java']"));
		
		js.executeScript("arguments[0].scrollIntoView();",element2);
		System.out.println(js.executeScript("return window.pageYOffset;"));

		
		*/
		//3. ScrollDown page unitll end of document
		
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		Thread.sleep(5000);
		
		//3. ScrollDown page initial position of document
		
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));

		driver.quit();

		
	}

}
