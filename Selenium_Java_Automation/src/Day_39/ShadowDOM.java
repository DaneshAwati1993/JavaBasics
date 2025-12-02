package Day_39;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOM {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://books-pwakit.appspot.com/");
		
		//This Element is inside single shadow DOM.
	
		SearchContext shadow = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
		Thread.sleep(1000);
		shadow.findElement(By.cssSelector("#input")).sendKeys("Welcome Danesh");
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://dev.automationtesting.in/shadow-dom");
		
		//This Element is inside single shadow DOM.

		SearchContext shadow11 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000);
		shadow11.findElement(By.cssSelector("#shadow-element")).getAttribute("value");
		System.out.println("Single Shadow DOM : "+shadow11);

		//This Element is inside 2 Nested shadow DOM.

		SearchContext shadow21 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000);

		SearchContext shadow22 = shadow21.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
		Thread.sleep(1000);

		shadow22.findElement(By.cssSelector("#nested-shadow-element")).getAttribute("value");
		System.out.println("Nested Shadow DOM : "+shadow22);

		//This Element is inside 3 Nested shadow DOM.

		SearchContext shadow31 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000);

		SearchContext shadow32 = shadow31.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
		Thread.sleep(1000);

		SearchContext shadow33 = shadow32.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
		Thread.sleep(1000);
		shadow33.findElement(By.cssSelector("#multi-nested-shadow-element")).getAttribute("value");
		System.out.println("Single Shadow DOM : "+shadow33);

		
		
		driver.quit();
	}

}
