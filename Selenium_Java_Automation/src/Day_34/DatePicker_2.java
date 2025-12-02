package Day_34;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker_2 {
	
	//Select Future Month and Year
	
	static void selectFutureMonthAndYear(WebDriver driver, String year, String month, String date)
	{
	
	while(true)
	{
		//Actual data
		String Cur_year=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		String Cur_month=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		
		if(Cur_month.equals(month) && Cur_year.equals(year))
		{
			break;
		}
		
		driver.findElement(By.xpath("//a[@title='Next']")).click(); 	//Next month
		//driver.findElement(By.xpath("//a[@title='Prev']")).click(); 	//Previous month
		
	}
	
	List<WebElement> alldates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));		

	for(WebElement dt:alldates)
	{
		if(dt.getText().equals(date))
		{
			dt.click();
			break;
		}
	}
	}
	
	//Select Past Month and Year
	
	static void selectPastMonthAndYear(WebDriver driver, String year, String month, String date)
	{
	
	while(true)
	{
		//Actual data
		String Cur_year=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		String Cur_month=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		
		if(Cur_month.equals(month) && Cur_year.equals(year))
		{
			break;
		}
		
		//driver.findElement(By.xpath("//a[@title='Next']")).click(); 	//Next month
		driver.findElement(By.xpath("//a[@title='Prev']")).click(); 	//Previous month
		
	}
	
	List<WebElement> alldates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));		

	for(WebElement dt:alldates)
	{
		if(dt.getText().equals(date))
		{
			dt.click();
			break;
		}
	}
	}

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		//Switch to Frame : 
		
		driver.switchTo().frame(0);
		
		//Method 1: Using sendKeys()
		
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("05/08/2026");
		
		//Method 2 : Using Date Picker element 
		//Expected Data
		//String year="2025";
		//String month="December";
		//String date="25";
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();		//Opens Date Picker
		
		//selectFutureMonthAndYear(driver,"2026","May","15");
		selectPastMonthAndYear(driver,"2025","May","15");


		
		
		System.out.println("Execution is passed...");
		
		//driver.quit();
	}

}
