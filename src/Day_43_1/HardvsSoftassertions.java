package Day_43_1;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardvsSoftassertions {

	
	//@Test
	void test_HardAssertions()
	{
		System.out.println("testing....");
		System.out.println("testing....");

		Assert.assertEquals(1, 2);	//Hard assertions
		
		System.out.println("testing....");
		System.out.println("testing....");
		
	}
	
	@Test
	void test_SoftAssertions()
	{
		System.out.println("testing....");
		System.out.println("testing....");
		
		SoftAssert sa=new SoftAssert();

		sa.assertEquals(1, 2);	//soft assertions
		
		System.out.println("testing....");
		System.out.println("testing....");
		
		sa.assertAll();	//mandatory
		
	}
	
	
	
}
