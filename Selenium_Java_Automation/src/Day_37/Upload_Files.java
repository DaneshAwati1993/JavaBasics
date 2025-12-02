package Day_37;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Upload_Files {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		//ChromeDriver driver=new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");	
		/*
		//Single File Uplaod : 
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("D:\\From_Old_Laptop\\Full_Back_Up\\Work\\LAC_RAC\\Evidences\\BIBI-4871\\BIBI-4887.odt");
		
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("BIBI-4887.odt"))
		{
			System.out.println("File Uplaoded Successfully");
		}
		else
		{
			System.out.println("File Uplaod is failed/wrong file is uplaoded...");
		}
		*/
		
		//Multiple Files Uplaod : 
		String File1="D:\\From_Old_Laptop\\Full_Back_Up\\Work\\LAC_RAC\\Evidences\\BIBI-4871\\BIBI-4887.odt";
		String File2="D:\\From_Old_Laptop\\Full_Back_Up\\Work\\LAC_RAC\\Evidences\\BIBI-4871\\BIBI-4887.pdf";
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(File1+"\n"+File2);
		
		int FileCount=driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		
		System.out.println("Number Of Files Uplaoded : "+FileCount);
		
		if(FileCount==2)
		{
			System.out.println("All Files Uplaoded Successfully");
		}
		else
		{
			System.out.println("Files not Uplaoded properly...");
		}
		
		
		//Verify all uplaoded files name : 
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("BIBI-4887.odt")
				&& driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("BIBI-4887.pdf"))
		{
			System.out.println("Correct Files are Uplaoded....");
		}
		else
		{
			System.out.println("File Uplaod is failed/wrong file is uplaoded...");
		}
		
	}

}
