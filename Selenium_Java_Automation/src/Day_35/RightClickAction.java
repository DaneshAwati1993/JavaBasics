package Day_35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickAction {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo/input.html");
		driver.manage().window().maximize();
		
		WebElement RightClick=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		
		Actions Act=new Actions(driver);
		
		Act.contextClick(RightClick).perform();
		
		//Actions on opened option : 
		
		driver.findElement(By.xpath("//input[@name='context-menu-input-yesno']")).click();
		driver.findElement(By.xpath("//input[@name='context-menu-input-yesno']")).click();
		driver.findElement(By.xpath("//select[@name='context-menu-input-select']")).click();
		driver.findElement(By.xpath("//select[@name='context-menu-input-select']//option[@value='2']")).click();

		
	}

}
