package Day_36;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenTheLinkInNewTab {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.amazon.in/");
		
		WebElement Sell=driver.findElement(By.xpath("//a[normalize-space()='Sell']"));
		
		Actions Act=new Actions(driver);
		
		//Control + Sell Page : 
		Act.keyDown(Keys.CONTROL).click(Sell).keyUp(Keys.CONTROL).perform();
		
		List<String> Ids=new ArrayList(driver.getWindowHandles());
		
		//Switch to Sell window : 
		driver.switchTo().window(Ids.get(1));
		
		driver.findElement(By.xpath("//a[@aria-label='Start selling to become seller on amazon']")).click();

		//Switch to Home window : 
		driver.switchTo().window(Ids.get(0));
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Mobile phones under 10000");

	}

}
