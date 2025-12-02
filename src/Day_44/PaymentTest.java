package Day_44;

import org.testng.annotations.Test;

public class PaymentTest {
	
	
	@Test(priority=1 , groups = {"sanity","regression","functional"})
	void PaymentinRupees()
	{
		System.out.println("This Is Payment is rupees....");
	}
	
	@Test(priority=2 , groups = {"sanity","regression","functional"})
	void PaymentinDollars()
	{
		System.out.println("This Is Payment is Dollars....");
	}

}
