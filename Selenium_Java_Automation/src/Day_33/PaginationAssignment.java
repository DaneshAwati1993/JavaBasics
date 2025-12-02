package Day_33;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationAssignment {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://datatables.net/examples/basic_init/alt_pagination.html");
		driver.manage().window().maximize();
		
		String page=driver.findElement(By.xpath("//div[@class='dt-layout-row']//button")).getText();
		int Total_Pages=Integer.parseInt(page)
		System.out.println("The Total Number of Pages : "+Total_Pages);
	}

}
