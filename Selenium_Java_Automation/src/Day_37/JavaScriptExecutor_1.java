package Day_37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutor_1 {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		//ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement Name=driver.findElement(By.xpath("(//input[@id='name'])[1]"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//JavascriptExecutor js=driver;
		
		//Passing the text into Name field : alternate of .sendKes()
		js.executeScript("arguments[0].setAttribute('value','Danesh')", Name);
		
		//Click action using javascriptexecutor : alternate of .click()
		WebElement btnMale=driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()", btnMale);
	}

}
