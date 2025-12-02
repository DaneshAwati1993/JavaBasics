package Day_32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	private static final int[] Price = null;

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		
		//Select departure location 
		driver.findElement(By.xpath("//select[@name='fromPort']")).click();
		driver.findElement(By.xpath("//option[@value='Philadelphia']")).click();
		
		//Select Destination location 

		driver.findElement(By.xpath("//select[@name='toPort']")).click();
		driver.findElement(By.xpath("//option[@value='Dublin']")).click();
		
		//Select Find flights button 

		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		
		//1.Find Total number of rows in table
		
		int rows1=driver.findElements(By.xpath("//table[@class='table']//tr")).size();
		System.out.println("Total Number of Rows in table : "+rows1);
				
		//2.Find Total number of columns in table
				
		int column=driver.findElements(By.xpath("//table[@class='table']//th")).size();
		System.out.println("Total Number of Columns in table : "+column);
		
		//get all rows price
		
		List<WebElement> priceElements =driver.findElements(By.xpath("//table[@class='table']//tr//td[6]"));
		
        double lowestPrice = Double.MAX_VALUE;
        int lowestRowIndex = -1;
        
        for (int i=0;i<priceElements.size();i++)
        {
        	 // Remove $ sign and parse
            String priceText = priceElements.get(i).getText().replace("$", "").trim();
            double price = Double.parseDouble(priceText);
            
            if (price < lowestPrice) 
            {
                lowestPrice = price;
                System.out.println(lowestPrice);
                lowestRowIndex = i + 1; // +1 because XPath index starts at 1
            }

        }
        
     // Click the button in the lowest price row
        String Flight=driver.findElement(By.xpath("//table//tr[" + lowestRowIndex + "]/td[3]")).getText();
        System.out.println("Filght Name : "+Flight);
        driver.findElement(By.xpath("//table//tr[" + lowestRowIndex + "]/td/input")).click();

        System.out.println("Selected flight with lowest price: $" + lowestPrice);
        
        
        //Form Filling : 
        
        driver.findElement(By.xpath("//input[@id='inputName']")).sendKeys("Danesh Awati");	//Name
        driver.findElement(By.xpath("//input[@id='address']")).sendKeys("Kanakadas badawane Vijayapur");	//Address
        driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Vijayapur");	//City
        driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Karnataka");	//State
        driver.findElement(By.xpath("//input[@id='zipCode']")).sendKeys("586019");	//Zipcode
        driver.findElement(By.xpath("//select[@id='cardType']")).click();	//cardtype dropdown select
        driver.findElement(By.xpath("//option[@value='visa']")).click();	//select card type from dropdown list
        driver.findElement(By.xpath("//input[@id='creditCardNumber']")).sendKeys("123456789012");	//Credit Card Number
        driver.findElement(By.xpath("//input[@id='creditCardMonth']")).sendKeys("11");	//Credit Card Month
        driver.findElement(By.xpath("//input[@id='creditCardYear']")).sendKeys("2028");	//Credit Card Year
        driver.findElement(By.xpath("//input[@id='nameOnCard']")).sendKeys("Danesh Awati");	//Name on Card
        driver.findElement(By.xpath("//input[@id='rememberMe']")).click();	//Remember me checkbox
        driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();	//Submit the Form
        
        String Validate=driver.findElement(By.xpath("//h1[normalize-space()='Thank you for your purchase today!']")).getText();
        
        if (Validate.equals("Thank you for your purchase today!"))
        {
        	System.out.println("Thanks You Visit once again!!!");
        }
        else
        {
        	System.out.println("Kindly request you to Retry for ticket Booking");
        }
        
        driver.quit();
	}

}
