package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//get url() : Open the url on browser
		
		driver.get("https://demo.nopcommerce.com/register");
		Thread.sleep(5000);
		
		//isDisplayed 
		//WebElement Logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		//System.out.println("Display Ststus : "+Logo.isDisplayed());
		
		boolean Logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
		System.out.println("Display Ststus : "+Logo);
		
		//isEnabled
		boolean FirstName=driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
		System.out.println("Field Status : "+FirstName);
		
		//isSeected
		WebElement male_rd=driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female_rd=driver.findElement(By.xpath("//input[@id='gender-female']"));

		System.out.println("Before Selection..........");
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		
		System.out.println("After Selection of male..........");
		male_rd.click();
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		
		System.out.println("After Selection of female..........");
		female_rd.click();
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());

		

	}

}
