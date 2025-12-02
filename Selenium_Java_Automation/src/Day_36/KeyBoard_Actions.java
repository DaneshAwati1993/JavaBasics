package Day_36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoard_Actions {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://text-compare.com/");
		
		Actions Act=new Actions(driver);
		
		driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Welcome to Selenium Danesh");
		
		//ctrl+A : Select All
		
		Act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		//ctrl+C : Copy the selected text
		
		Act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		//tab : move the cursor to next window
		
		Act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		//ctrl+V : Paste the selected text

		Act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();

		String Text=driver.findElement(By.xpath("//textarea[@id='inputText2']")).getAttribute("value");
		
		
		if (Text.equals("Welcome to Selenium Danesh"))
		{
			System.out.println("KeyBoard Actions Perfomred absolutely correct...");
		}
		else
		{
			System.out.println("KeyBoard Actions not Perfomred  correctly...");
		}
	}

}
