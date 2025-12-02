package Day_43_1;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC1 {
	
	
	@Test
	void TC01()
	{
		System.out.println("This is the abc from TC01.. ");
	}

	@BeforeTest
	void bt()
	{
		System.out.println("This is Before Test Method");
	}
}
