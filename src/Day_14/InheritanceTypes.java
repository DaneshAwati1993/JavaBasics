package Day_14;


class A 
{
	int a=100;
	void display()
	{
		System.out.println(a);
	}
}

class B extends A
{
	int b;
	void Show()
	{
		System.out.println(b);
	}
}

class C extends B
{
	int c;
	void print()
	{
		System.out.println(c);
	}
}







public class InheritanceTypes {

	public static void main(String[] args) {
		
		/*
		B bobj=new B();
		
		System.out.println(bobj.a);
		System.out.println(bobj.b);
		
		bobj.display();
		bobj.Show();
		
		*/
		
		C obj=new C();
		obj.b=200;
		obj.c=300;
		
		System.out.println(obj.a);
		System.out.println(obj.b);
		System.out.println(obj.c);
		
		

	}

}
