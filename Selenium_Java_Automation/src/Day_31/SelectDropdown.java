package Day_31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class SelectDropdown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drpcountryEle=driver.findElement(By.xpath("//select[@id='country']"));
		Select drpCountry=new Select(drpcountryEle);
		
		//Select country from dropdown
		
		//drpCountry.selectByVisibleText("India");
		//drpCountry.selectByValue("india");
		//drpCountry.selectByIndex(9);
		
		
		//Capture the options from the dropdown
		
		List<WebElement>options=drpCountry.getOptions();
		System.out.println("Number of Options in the dropdown : "+options.size());
		
		//Printing all the options from dropdown
		/*
		for (int i=0;i<options.size();i++)
		{
			System.out.println(options.get(i).getText());
		}
		*/
		
		//enhance for loop
		for (WebElement op:options)
		{
			System.out.println(op.getText());
		}
	}

}
