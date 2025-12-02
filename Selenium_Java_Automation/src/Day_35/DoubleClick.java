package Day_35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		
		//Switch to Frame : 
		
		driver.switchTo().frame("iframeResult");

		WebElement Box1=driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement Box2=driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement btnCopy=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));

		Box1.clear();
		Box1.sendKeys("Welcome danesh");
		
		//Double click action on button
		Actions Act=new Actions(driver);
		
		Act.doubleClick(btnCopy).perform();
		
		String text=Box2.getAttribute("value");
		System.out.println("Copied Object : "+text);
		
		//Validation Box2=Welcome danesh
		
		if(text.equals("Welcome danesh"))
		{
			System.out.println("Copy has been done Successfully");
		}
		else
		{
			System.out.println("Actiona Failed");
		}
		
	}

}
