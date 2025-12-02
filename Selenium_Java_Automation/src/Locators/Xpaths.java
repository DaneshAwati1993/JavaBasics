package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpaths {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//XPath with single attribute 
		//driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Mobiles");
		
		//XPath with multiple attributes
		//driver.findElement(By.xpath("//input[@id='small-searchterms'][@placeholder='Search store']")).sendKeys("Mobiles");
		
		
		//XPath with Operators 
		//driver.findElement(By.xpath("//input[@id='small-searchterms' and @placeholder='Search store']")).sendKeys("Samsung Mobiles");
		
		//driver.findElement(By.xpath("//input[@id='small-searchterms' or @placeholder='asdf']")).sendKeys("Samsung Mobiles");
		
		//XPath with inner text
		
		//driver.findElement(By.xpath("//button[text()='Search']")).click();
		
		//boolean displaystatus=driver.findElement(By.xpath("//h2[text()='Welcome to our store']")).isDisplayed();
		//System.out.println(displaystatus);
		
		//String value=driver.findElement(By.xpath("//h2[text()='Welcome to our store']")).getText();
		//System.out.println(value);
		
		//XPath with contains()
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Sea')]")).sendKeys("Mobiles");
		
		
		//XPath with start-with()
		//driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]")).sendKeys("Mobiles");
		
		//Chained XPaths 
		
		boolean displaystatus=driver.findElement(By.xpath("//div[@class='header-logo']/a/img")).isDisplayed();
		System.out.println(displaystatus);
		
		


	}

}
