package Day_44;

import org.testng.annotations.Test;

public class LoginTests {
	
	
	@Test(priority=1 , groups = {"sanity"})
	void LoginByEmail()
	{
		System.out.println("This Is Login By Email....");
	}
	
	@Test(priority=2 , groups = {"sanity"})
	void LoginByfacebook()
	{
		System.out.println("This Is Login By facebook....");
	}

	@Test(priority=3 , groups = {"sanity"})
	void LoginBytwitter()
	{
		System.out.println("This Is Login By Twitter....");
	}

}
