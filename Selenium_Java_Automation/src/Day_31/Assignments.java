package Day_31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignments {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		//Assignment 1 : Handle country/state dropdown with/without select class : 
		
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().window().maximize();
		
		//Country dropdown selection
		//a.count total number of options
		//b.print all the options
		//c.select any 1 option
		
		driver.findElement(By.xpath("//select[@id='country-list']")).click();
		
		List<WebElement> drpCountry=driver.findElements(By.xpath("//select[@id='country-list']//option"));
		System.out.println("Number of Countries : "+drpCountry.size());		//a.count total number of options
		
		//enhance for loop
		for (WebElement dc:drpCountry)
			{
				System.out.println(dc.getText());							//b.print all the options
			}
		
		driver.findElement(By.xpath("//option[@value='4']")).click();		//c.select any 1 option
		

		//State dropdown selection
		//a.count total number of options
		//b.print all the options
		//c.select any 1 option
				
		driver.findElement(By.xpath("//select[@id='state-list']")).click();

		List<WebElement> drpState=driver.findElements(By.xpath("//select[@id='state-list']//option"));
		System.out.println("Number of States : "+drpState.size());		//a.count total number of options
				
		//enhance for loop
		for (WebElement ds:drpState)
			{
				System.out.println(ds.getText());							//b.print all the options
			}
				
		driver.findElement(By.xpath("//option[@value='21']")).click();		//c.select any 1 option
		
		
		//Assignment 2 : Hidden dropdowns--orange hrm-pim-employee status

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/");
		driver.manage().window().maximize();
		
		//Login steps :
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

		//Click to PIM : 
		
		driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();
		
		//orange hrm-pim-employee status
		//click dropdown :
		
		driver.findElement(By.xpath("//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-container']/div[@class='oxd-layout-context']/div[@class='orangehrm-background-container']/div[@class='oxd-table-filter']/div[@class='oxd-table-filter-area']/form[@class='oxd-form']/div[@class='oxd-form-row']/div[@class='oxd-grid-4 orangehrm-full-width-grid']/div[7]/div[1]/div[2]/div[1]/div[1]")).click();
				
		Thread.sleep(5000);
		
		List<WebElement> EmpStatus=driver.findElements(By.xpath("//div[@role='listbox']//span"));
		
		System.out.println("Number of Options :"+EmpStatus.size());
		
		//get the list of dropdown value : 
		
		//enhance for loop
		for (WebElement ES:EmpStatus)
			{
				System.out.println(ES.getText());
			}
		
		//Select 1 option : 
		
		driver.findElement(By.xpath("//span[normalize-space()='Engineering']")).click();
		
		
		//Assignement 3 : https://testautomationpractice.blogspot.com/ select multiple colors
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Select colors : 
		
		driver.findElement(By.xpath("//select[@id='colors']//option[1]")).click();
		driver.findElement(By.xpath("//select[@id='colors']//option[3]")).click();
		driver.findElement(By.xpath("//select[@id='colors']//option[5]")).click();		
		
		
	}

}
