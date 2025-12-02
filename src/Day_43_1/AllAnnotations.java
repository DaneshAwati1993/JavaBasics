package Day_43_1;


import org.testng.annotations.*;

public class AllAnnotations {
	
	@BeforeSuite
	void bs()
	{
		System.out.println("This is Before Suite Method");
	}
	
	@AfterSuite
	void as()
	{
		System.out.println("This is After Suite Method");
	}
	
	@BeforeTest
	void bt()
	{
		System.out.println("This is Before Test Method");
	}
	
	@AfterTest
	void at()
	{
		System.out.println("This is After Test Method");
	}
	
	@BeforeClass
	void bc()
	{
		System.out.println("This is Before Class Method");
	}
	
	@AfterClass
	void ac()
	{
		System.out.println("This is After Class Method");
	}
	
	@BeforeMethod
	void bm()
	{
		System.out.println("This is Before Method Method");
	}
	
	@AfterMethod
	void am()
	{
		System.out.println("This is After Method Method");
	}
	
	@Test
	void TM1()
	{
		System.out.println("This is  Test Method TM1..");
	}
	
	@Test
	void TM2()
	{
		System.out.println("This is  Test Method TM2..");
	}
	
	

}
