package Day_3;

public class Operators {

	public static void main(String[] args) 
	{
		// 1) Arithmetic Operators  + - * / %
		/*
		int a=10, b=20;
		
		int result=(b+a);
		
		System.out.println("Sum of a and b is:"+result);		
		System.out.println("Sum of a and b is:"+(b+a));
		System.out.println("Substraction of a and b is:"+(b-a));
		System.out.println("Multiplication of a and b is:"+(b*a));
		System.out.println("Divison of a and b is:"+(b/a));
		System.out.println("Modulo Divison of a and b is:"+(b%a));
		*/
		
		// 2) Relational/Comparision Operators > < >= <= != ==
		
		int a=20, b=10;
		
		System.out.println(a>b); //true
		System.out.println(a>b); //false
		System.out.println(a>=b); //true
		System.out.println(a<=b); //false
		//System.out.println(a!=b); //true
		//System.out.println(a==b); //false
		//case-2
		
		
		b=20;
		System.out.println(a!=b); //false
		System.out.println(a==b); //true
		
		boolean c=a>b;
		System.out.println(c); //false
		
		//3 Logical operators  &&  || !
		// works for only boolean inputs
		
		boolean x=true;
		boolean y=false;
		
		System.out.println(x  &&  y);  //false
		System.out.println(x  ||  y);  //true
		System.out.println(!y);  //true
		System.out.println(!x);  //false
		
		boolean b1=10>20;
		
		System.out.println(b1);  //false
		
		boolean b2=10<20;
		
		System.out.println(b1  &&  b2);  //false
		System.out.println(b1  ||  b2);  //true
		
		System.out.println(10>20);  //false
		System.out.println((10<20) && (20>10));  //true
		

		
	}

}
