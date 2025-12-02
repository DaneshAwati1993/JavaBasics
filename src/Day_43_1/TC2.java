package Day_43_1;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class TC2 {
	
	
	@Test
	void TC02()
	{
		System.out.println("This is the xyz from TC02.. ");
	}

	@AfterTest
	void at()
	{
		System.out.println("This is After Test Method");
	}
}
