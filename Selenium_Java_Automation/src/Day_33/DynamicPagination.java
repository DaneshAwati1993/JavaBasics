package Day_33;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPagination {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		
		//Pagination : 
		
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li")); 
        int totalPages = pages.size();
        
        System.out.println("Total Number of Pages : "+totalPages);
        
        for (int i = 1; i <= totalPages; i++) 
        {
            // Click pagination button
            driver.findElement(By.xpath("//ul[@id='pagination']/li[" + i + "]")).click();
            Thread.sleep(1000); // wait for page to load

            // Get table rows
            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']//tr"));

            for (WebElement row : rows) 
            {
                List<WebElement> columns = row.findElements(By.tagName("td"));

                // Print row values
                for (WebElement col : columns) {
                    System.out.print(col.getText() + " | ");
                }
                System.out.println();
            }
            System.out.println("----- End of Page " + i + " -----");
        }

        driver.quit();
		
	}

}
