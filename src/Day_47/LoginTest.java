package Day_47;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {
	
	WebDriver driver;
	
	
	@BeforeClass
	void setup()
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://bimbo-sv-qa.ivycpg.com/web/DMS");
	}
	
	@Test
	void testLogin()
	{
		LoginPage1 lp=new LoginPage1(driver);
		lp.setUserName("L1_user");
		lp.setPassword("1");
		lp.clickLogin();
		
		Assert.assertEquals(driver.getTitle(), "IvyDMS");
	}

	@AfterClass
	void teardown()
	{
		driver.quit();
	}
}
