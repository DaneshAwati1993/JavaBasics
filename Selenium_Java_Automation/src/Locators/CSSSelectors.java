package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectors {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		
		//css selectors.
		
		//tag id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Mobiles");
		
		//tag class 
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Mobiles");
		
		//tag attribute 
		//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("Mobiles");
		
		//tag class attribute 
		driver.findElement(By.cssSelector("input.search-box-text[id='small-searchterms']")).sendKeys("Mobiles");
	}

}
