package Day_11;

public class Constructors {
	
	int x,y;
	
	Constructors()			//Default Connstructors
	{
		x=100;
		y=150;
	}
	
	Constructors(int a, int b)		//Parametrized Connstructors
	{
		x=a;
		y=b;
	}
	
	void sum()
	{
		System.out.println(x+y);
	}

	public static void main(String[] args) {
		
		//Constructors c=new Constructors();		//Invoke efault Constructors
		Constructors c=new Constructors(10,20);		//Parametrized  Constructors
		c.sum();
		
		

	}

}
