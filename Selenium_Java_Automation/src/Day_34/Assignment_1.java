package Day_34;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://dummy-tickets.com/buyticket");
		driver.manage().window().maximize();
		
		//1. Auto Suggestion & Date Picker 

		driver.findElement(By.xpath("//a[normalize-space()='Both']")).click();
		driver.findElement(By.xpath("//input[@value='roundtripfh']")).click();
		
		//Select  from details : 
		
		WebElement FromInput=driver.findElement(By.xpath("//form[@id='both_round']//div[@class='col-sm-12 p-0 suggestion-container']//input[@name='source[]']"));
		FromInput.click();
		FromInput.sendKeys("mumba");
		
		Thread.sleep(7000);
		
		List<WebElement> From=driver.findElements(By.xpath("//div[@id='roundtripfh']//li"));
		
		System.out.println("Number of airports : "+From.size());
		
		for (int i=0;i<From.size();i++)
		{
			System.out.println("From Station :" +From.get(i).getText());
			
			if (From.get(i).getText().contains("Chhatrapati Shivaji International Airport"))
			{
				From.get(i).click();
				break;
			}
		}
		
		//Select  TO details : 
		
		WebElement ToInput=driver.findElement(By.xpath("//form[@id='both_oneway']//div[@class='col-sm-12 p-0 suggestion-container']//input[@name='destination[]']"));
		Thread.sleep(7000);
		
		ToInput.click();
		ToInput.sendKeys("lisb");
		
		Thread.sleep(7000);
		
		List<WebElement> To=driver.findElements(By.xpath("//div[@id='roundtripfh']//li"));
		
		System.out.println("Number of airports : "+To.size());
		
		for (int i=0;i<To.size();i++)
		{
			System.out.println("From Station :" +To.get(i).getText());
			
			if (To.get(i).getText().contains("Lisbon Airport"))
			{
				To.get(i).click();
				break;
			}
		}
		
		
	}

}
