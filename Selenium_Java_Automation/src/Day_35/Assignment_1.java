package Day_35;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_1 {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//Double click : 
		
		WebElement Field1=driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement Field2=driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement btnCopy=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));

		Field1.clear();
		Field1.sendKeys("Welcome to Selenium Danesh");
		
		Actions Act=new Actions(driver);
		
		Act.doubleClick(btnCopy).build().perform();
		
		String Text=Field2.getAttribute("value");
		
		System.out.println("Copied Value : "+Text);
		
		if(Text.equals("Welcome to Selenium Danesh"))
		{
			System.out.println("Copied Successfully..");
		}
		else
		{
			System.out.println("Text not copied correctly..");
		}
		
		//Drag and Drop 
		
		WebElement Source=driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement Target=driver.findElement(By.xpath("//div[@id='droppable']"));

		Act.dragAndDrop(Source, Target).perform();
		
	}

}
