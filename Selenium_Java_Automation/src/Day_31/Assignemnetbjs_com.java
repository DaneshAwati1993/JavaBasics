package Day_31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignemnetbjs_com {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.bjs.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@placeholder='What are you looking for today?']")).sendKeys("Water");
		Thread.sleep(5000);
		
		List<WebElement> Options=driver.findElements(By.xpath("//div[@class='list list-group']"));
		
		System.out.println("List of options : "+Options.size());
		
		
		for (int i=0;i<Options.size();i++)
		{
			System.out.println(Options.get(i).getText());
			
			if (Options.get(i).getText().equals("coconut water"))
			{
				Options.get(i).click();
				break;
			}
		}
	}

}
