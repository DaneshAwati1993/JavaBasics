package Day_35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignemnt_2 {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		//Drag & Drop : 
		
		WebElement Source1=driver.findElement(By.xpath("//a[normalize-space()='BANK']"));
		WebElement Target1=driver.findElement(By.xpath("//ol[@id='bank']//li[@class='placeholder']"));
		WebElement Source2=driver.findElement(By.xpath("//section[@id='g-container-main']//li[2]//a"));
		WebElement Target2=driver.findElement(By.xpath("//ol[@id='amt7']//li[@class='placeholder']"));
		WebElement Source3=driver.findElement(By.xpath("//a[normalize-space()='SALES']"));
		WebElement Target3=driver.findElement(By.xpath("//ol[@id='loan']//li[@class='placeholder']"));
		WebElement Source4=driver.findElement(By.xpath("//div[@id='products']//ul//li[4]//a"));
		WebElement Target4=driver.findElement(By.xpath("//ol[@id='amt8']//li[@class='placeholder']"));

		Actions Act=new Actions(driver);
		
		Act.dragAndDrop(Source1, Target1).perform();
		Act.dragAndDrop(Source2, Target2).perform();
		Act.dragAndDrop(Source3, Target3).perform();
		Act.dragAndDrop(Source4, Target4).perform();
		
		String Text=driver.findElement(By.xpath("//div[@class='table4_result']//a")).getText();
		
		if(Text.equals("Perfect!"))
		{
			System.out.println("Drag & Drop Actions Performed Perfectly...");
		}

	}

}
