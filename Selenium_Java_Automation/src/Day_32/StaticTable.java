package Day_32;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1.Find Total number of rows in table
		
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("Total Number of Rows in table : "+rows);
		
		//2.Find Total number of columns in table
		
		int column=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("Total Number of Columns in table : "+column);
		
		//3. Read data from specifica row and column
		/* 
		
		String bookname=driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		
		System.out.println(bookname);
		
		String bookname1=driver.findElement(By.xpath("//table[@name='BookTable']//tr[7]//td[3]")).getText();
		
		System.out.println(bookname1);
		
		
		System.out.println("BookName"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
		
		//Write all column and rows data from the table
		
		for (int r=2;r<=rows;r++)
		{
			for(int c=1;c<=column;c++)
			{
				String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(value+"\t");
			}
			System.out.println();
		}
		*/
		
		//5. Print all the books name whose Author is Mukesh
		/*
		for (int r=2;r<=rows;r++)
		{
			String AuthorName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			
			if(AuthorName.equals("Mukesh"))
			{
				String BookName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println(BookName+"\t"+AuthorName);
			}
		}
		System.out.println();
		*/
		
		//6. Find the price of all the books 
		int Total=0;
		for (int r=2;r<=rows;r++)
		{
			String Price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			Total=Total+Integer.parseInt(Price);
		}
		System.out.println("Total prices of the all Books : "+Total);
	}
	

}
