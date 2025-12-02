package Day_34;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_2 {
	
	static void selectDate(WebDriver driver, String year, String month, String date)
	{
	//Select Year :
	WebElement yeardropdown=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
	Select selectYear=new Select(yeardropdown);
	selectYear.selectByVisibleText(year);
					
	//Select month :
	WebElement monthdropdown=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
	Select selectMonth=new Select(monthdropdown);
	selectMonth.selectByVisibleText(month);
					
					
	//Select the Date : 
					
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

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://www.dummyticket.com/dummy-ticket-for-visa-application/");

		
		//Select Radio Button : 
		
		driver.findElement(By.xpath("//input[@id='product_3186']")).click();
		
		//Passenger details:

		driver.findElement(By.xpath("//input[@id='travname']")).sendKeys("Danesh");
		driver.findElement(By.xpath("//input[@id='travlastname']")).sendKeys("Awati");
		driver.findElement(By.xpath("//input[@id='dob']")).click();
		//DOB selection 
		
		String year="1990";
		String month="Jan";
		String date="1";
		
		selectDate(driver,year,month,date);
		
		driver.findElement(By.xpath("//input[@id='sex_1']")).click();
		driver.findElement(By.xpath("//input[@id='traveltype_2']")).click();
		driver.findElement(By.xpath("//input[@id='fromcity']")).sendKeys("Mumbai");
		driver.findElement(By.xpath("//input[@id='tocity']")).sendKeys("Banglore");
		
		//Departure : 
		driver.findElement(By.xpath("//input[@id='departon']")).click();

		selectDate(driver,"2025","Sep","1");
		
		//Return : 
		
		driver.findElement(By.xpath("//input[@id='returndate']")).click();

		selectDate(driver,"2025","Sep","5");
		
		
		driver.findElement(By.xpath("//span[@id='select2-reasondummy-container']")).click();
		
		//Purpose of Dummy Ticket : 
		List<WebElement> Purpose=driver.findElements(By.xpath("//ul[@role='listbox']//li"));
		System.out.println("Total Number of Purposes : "+Purpose.size());

		
		
		for (int i=0;i<Purpose.size();i++)
		{
			System.out.println(Purpose.get(i).getText());
			if(Purpose.get(i).getText().contains("Visa application"))
			{
				Purpose.get(i).click();
				break;
			}
		}
		
		driver.findElement(By.xpath("//input[@id='deliverymethod_2']")).click();
		driver.findElement(By.xpath("//input[@id='billname']")).sendKeys("XYZ ABC City DEF State");
		driver.findElement(By.xpath("//input[@id='billing_phone']")).sendKeys("1234567890");
		driver.findElement(By.xpath("//input[@id='billing_email']")).sendKeys("1234567890@dummymail.com");
		driver.findElement(By.xpath("//input[@id='billing_address_1']")).sendKeys("XYZ ABC City DEF State");
		driver.findElement(By.xpath("//input[@id='billing_city']")).sendKeys("XYZ ABC City");
		driver.findElement(By.xpath("//span[@id='select2-billing_state-container']")).click();
		
		List <WebElement> States=driver.findElements(By.xpath("//ul[@id='select2-billing_state-results']//li"));
		for (int i=0;i<States.size();i++)
		{
			if(States.get(i).getText().contains("Karnataka"))
			{
				States.get(i).click();
				break;
			}
		}
		
		driver.findElement(By.xpath("//input[@id='billing_postcode']")).sendKeys("586001");
		driver.findElement(By.xpath("//button[@id='place_order']")).click();
		
		
		
		//driver.quit();
	}

}
