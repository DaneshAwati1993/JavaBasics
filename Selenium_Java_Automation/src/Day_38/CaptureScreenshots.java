package Day_38;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshots {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://en.wikipedia.org/wiki/Time_zone");	
		
		//1. Full Page Screenshot
		TakesScreenshot ts=(TakesScreenshot) driver;
		
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		File Targetfile=new File(System.getProperty("user.dir")+"\\screenshot\\fullpage.png");
		sourcefile.renameTo(Targetfile);		//copy sorcefile to target file
		
		
		
		//2. Particular element section need to capture : 
		WebElement SS1=driver.findElement(By.xpath("//p[3]"));
		
		File sourcefile1=SS1.getScreenshotAs(OutputType.FILE);
		File Targetfile1=new File(System.getProperty("user.dir")+"\\screenshot\\selectedportion.png");
		sourcefile1.renameTo(Targetfile1);		//copy sorcefile to target file
		
		//3. Particular element need to capture : 
		WebElement SS2=driver.findElement(By.xpath("(//img[@class='mw-file-element'])[3]"));
				
		File sourcefile2=SS2.getScreenshotAs(OutputType.FILE);
		File Targetfile2=new File(System.getProperty("user.dir")+"\\screenshot\\particulerimage.png");
		sourcefile2.renameTo(Targetfile2);		//copy sorcefile to target file
		
		
		driver.quit();
	}

}
