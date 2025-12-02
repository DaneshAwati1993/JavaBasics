package Day_19;


class Parent
{
	String name="Danesh";
	
	void m1()
	{
		System.out.println("This is m1 from Parent..");
	}
			
}

class Child extends Parent
{
	int id=101;
	
	void m2()
	{
		System.out.println("This is m2 from Child..");
	}
			
}

public class TypeCastingObjects1 {

	public static void main(String[] args) {


		/*
		Child c =new Child();
		System.out.println(c.name);
		c.m1();
		System.out.println(c.id);
		c.m2();
		*/
		
		/*
		Parent p=new Child();		//upcasting
		System.out.println(p.name);
		p.m1();
		System.out.println(p.id);	//We cannot access
		p.m2();
		*/
		
		//downcasting
		Parent p=new Parent();
		Child c=(Child)p;
		
		System.out.println(c.name);
		c.m1();
		System.out.println(c.id);
		c.m2();
		
		

	}

}
