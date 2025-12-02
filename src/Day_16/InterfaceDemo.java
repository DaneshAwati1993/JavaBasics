package Day_16;

interface Shape
{
	int Length=10;		//final & static
	int width=20;		//final & static
	
	void Circle();			//	Abstarct method
	
	default void Square()
	{
		System.out.println("This is Square-Default method");
	}
	
	static void Rectangle()
	{
		System.out.println("This is Rectangle-Static method");
	}
}


public class InterfaceDemo implements Shape
{
	public void Circle()
	{
		System.out.println("This is Circle-Static method");
	}
	
	void Triangle()
	{
		System.out.println("This is Triangle");
	}
	
	int x=100, y=200;

	public static void main(String[] args) {
		
		//Scenario 1 
		
		
		InterfaceDemo idobj=new InterfaceDemo();
		//idobj.Circle();				//abstract
		//idobj.Square();				//default
		//Shape.Rectangle();			//Static methods can directly access from Interface
		idobj.Triangle();
		
		System.out.println(idobj.x+idobj.y);

		
		//Scenario 2
		
		Shape sh=new InterfaceDemo();
		sh.Circle();				//abstract
		sh.Square();				//default
		Shape.Rectangle();			//Static methods can directly access from Interface
		//sh.Triangle();			//We can't access
		
		System.out.println(Shape.Length * Shape.width);		//Allowing acces to static variables.
		System.out.println(sh.x + sh.y); 					//We can't access
	}

}
