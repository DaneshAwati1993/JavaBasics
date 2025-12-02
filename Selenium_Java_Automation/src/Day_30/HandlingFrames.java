package Day_30;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrames {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//Frame 1 
		WebElement Frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(Frame1);
		
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
		
		driver.switchTo().defaultContent();
		
		//Frame 2
		WebElement Frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(Frame2);
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Selenium");
		
		driver.switchTo().defaultContent();
		
		
		//Frame 3
		WebElement Frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(Frame3);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Java");
		
		//Inner I frame of frame 3
		driver.switchTo().frame(0);		//Switching frame using index
		
		//driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']")).click();
		
		WebElement rdbutton=driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", rdbutton);
		
		driver.switchTo().defaultContent();
		
		
		//Frame 5
		//WebElement Frame5=driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		//driver.switchTo().frame(Frame5);
		//driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Frame 5 Welcome");
		
		
		
		driver.get("https://ui.vision/demo/webtest/frames/frame_5.html");
		driver.findElement(By.xpath("//a[@href='https://a9t9.com']")).click();
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		WebElement Image=driver.findElement(By.xpath("//a[@id='logo']/img"));
		Image.isDisplayed();
		System.out.println("Log is displayed :" +Image);
	}

}
