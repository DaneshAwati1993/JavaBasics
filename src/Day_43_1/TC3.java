package Day_43_1;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TC3 {
	
	
	@Test
	void TC03()
	{
		System.out.println("This is the pqr from TC03.. ");
	}

	@AfterSuite
	void as()
	{
		System.out.println("This is After Suite Method");
	}
	
	@BeforeSuite
	void bs()
	{
		System.out.println("This is Before Suite Method");
	}
}
