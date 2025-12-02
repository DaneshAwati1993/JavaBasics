 package Day_11;

public class Greetings {
	
	//1. No Params   No returns value

	void m1()
	{
		System.out.println("Hello......");
	}
	
	//2. No Params    returns value
	
	String m2()
	{
		return("Hello How are you");
	}
	
	//3. Takes Params   No returns value
	void m3(String name)
	{
		System.out.println("Hello " +name);
	}
	
	//4. Takes Params   returns value
	
	String m4(String name)
	{
		return("Hello "+name);
	}

}
