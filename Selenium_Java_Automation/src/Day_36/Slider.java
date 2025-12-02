package Day_36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		
		Actions Act=new Actions(driver);
		
		WebElement min_Slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
		WebElement max_Slider=driver.findElement(By.xpath("//span[2]"));

		System.out.println("Location of Minimum Slider : "+min_Slider.getLocation());
		System.out.println("Location of Maximum Slider : "+max_Slider.getLocation());
		
		Act.dragAndDropBy(min_Slider, 100, 0).perform();
		
		System.out.println("Location of Minimum Slider post offset: "+min_Slider.getLocation());

		Act.dragAndDropBy(max_Slider, -100, 0).perform();
		
		System.out.println("Location of Maximum Slider post offset: "+max_Slider.getLocation());
		
		
		
		
	}

}
