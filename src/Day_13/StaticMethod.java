package Day_13;

public class StaticMethod {
	
	static int a=10;		//static variable
	int b=20;				//non-static variable
	
	static void m1()		//static method
	{
		System.out.println("This is m1 static method..............");
	}
	
	void m2()				//non-static method
	{
		System.out.println("This is m2 non-static method..............");
	}
	
	void m()
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
	}



	/*public static void main(String[] args) {

		//1. Static methods can access static stuffs directly .
		
		//System.out.println(a);
		//m1();
		
	
		
		//System.out.println(b);	//Cannot access b is non-static variable
		//m2();						//Cannot access m2 is non-static method
		
		//2. Static methods  can access non-static stuff through object
		
		//StaticMethod st=new StaticMethod();
		
	
		//System.out.println(st.b);
		//st.m2();
		

		
		//st.m();

	}*/
	
}

