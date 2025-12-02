package Day_38;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensions {

	public static void main(String[] args) {
		
		ChromeOptions Options=new ChromeOptions();
		
		File file=new File("D:\\Danesh_OneDrive\\OneDrive\\Automation_Testing_Preparation\\CRX_Plugins\\SelectorsHub-Chrome-Web-Store.crx");
		
		Options.addExtensions(file);
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://text-compare.com/");
		

		
	}

}
