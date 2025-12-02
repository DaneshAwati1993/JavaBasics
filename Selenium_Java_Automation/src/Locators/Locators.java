package Locators;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Locators {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		
		//name :
		//driver.findElement(By.name("UserName")).sendKeys("L1_user");
		
		//ID
		//driver.findElement(By.id("Password")).sendKeys("1");
		
		//link text
		//driver.findElement(By.id("Login")).click();
		
		//tagname
		
		List<WebElement> Links=driver.findElements(By.tagName("a"));
		System.out.println("Total no. of links : "+Links.size());
		
		List<WebElement> img=driver.findElements(By.tagName("a"));
		System.out.println("Total no. of links : "+img.size());
		
		
		
		
		
		
		
		
		
		

	}

}
