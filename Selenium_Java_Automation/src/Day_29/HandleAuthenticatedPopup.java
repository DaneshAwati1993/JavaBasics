package Day_29;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAuthenticatedPopup {

	public static void main(String[] args) {

		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		
		//driver.navigate().to("http://the-internet.herokuapp.com/basic_auth");
		
		driver.navigate().to("http://admin:admin@the-internet.herokuapp.com/basic_auth");
	}

}
