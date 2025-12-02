package Day_44;

import org.testng.annotations.Test;

public class SignUpTest {
	
	
	@Test(priority=1 , groups = {"regression"})
	void SingUpByEmail()
	{
		System.out.println("This Is SingUp By Email....");
	}
	
	@Test(priority=2 , groups = {"regression"})
	void SingUpByfacebook()
	{
		System.out.println("This Is SingUp By facebook....");
	}

	@Test(priority=3 , groups = {"regression"})
	void SingUpBytwitter()
	{
		System.out.println("This Is SingUp By Twitter....");
	}

}
