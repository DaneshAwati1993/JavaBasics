package Day_31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchAutoDropdown {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
		Thread.sleep(5000);
		
		List<WebElement> Options=driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		
		System.out.println("List of options : "+Options.size());
		/*
		for (WebElement op:Options)
		{
			System.out.println(op.getText());
		}
		*/
		
		for (int i=0;i<Options.size();i++)
		{
			System.out.println(Options.get(i).getText());
			
			if (Options.get(i).getText().equals("selenium"))
			{
				Options.get(i).click();
				break;
			}
		}
	}

}
