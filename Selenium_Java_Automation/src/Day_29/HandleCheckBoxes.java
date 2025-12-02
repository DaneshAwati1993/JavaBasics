package Day_29;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Select Specific Checkbox : Sunday
		//driver.findElement(By.xpath("//input[@value='sunday']")).click();
		
		//Select all check boxes
		
		List<WebElement>checkBoxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type=\"checkbox\"]"));
		/*
		for (int i=0;i<checkBoxes.size();i++)
		{
			checkBoxes.get(i).click();
		}
		
		
		for(WebElement checkBox:checkBoxes)
		{
			checkBox.click();
		}
		*/
		
		//Select last 3 checkboxes
		//having total 7 checkbox need to select last 3 : 7-3=4
		/*
		for (int i=4;i<checkBoxes.size();i++)
		{
			checkBoxes.get(i).click();
		}
		*/
		
		//Select first 3 checkboxes
		/*
		for (int i=0;i<3;i++)
		{
			checkBoxes.get(i).click();
		}
		*/
		
		//Unselect teh selected checkboxes
		for (int i=0;i<3;i++)
		{
			checkBoxes.get(i).click();
		}
		
		Thread.sleep(3000);
		
		for (int i=0;i<checkBoxes.size();i++)
		{
			if(checkBoxes.get(i).isSelected())
			{
			checkBoxes.get(i).click();
			}
		}
		
	}

}
