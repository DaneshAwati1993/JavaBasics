package Assignments;

public class Assignment_Day_4 {

	public static void main(String[] args) {


		//Assignment 1 : largest of 2 number
		
		//Type 1 : using if else
		
		int a=30, b=20;
				
		if (a>b)
			System.out.println("a is largest number :"+a);
		else
			System.out.println("b is largest number :"+b);
		
		//Type 2 : Using Ternary opertaions
		
		
		
		String c=(a>b)? "a is largest number" : "b is largest number";
		System.out.println(c);
		
		
		//Assignment 2 : Smallest of 3 Numbers
		
		int d=1, e=5, f=8;
		
		if (d<e && d<f)
			System.out.println("d is Smallest number :"+d);
		else if (e<f && e<d)
			System.out.println("e is Smallest number :"+e);
		else
			System.out.println("f is Smallest number :"+f);
		
		
		//Assignment 3 : Print week number using weekname
		
		String Weekname="Saturday";
		
		switch(Weekname)
		{
		case "Sunday" : System.out.println("The Weeknum is :"+1); break;
		case "Monday" : System.out.println("The Weeknum is :"+2); break;
		case "Tuesday" : System.out.println("The Weeknum is :"+3); break;
		case "Wednesday" : System.out.println("The Weeknum is :"+4); break;
		case "Thrusday" : System.out.println("The Weeknum is :"+5); break;
		case "Friday" : System.out.println("The Weeknum is :"+6); break;
		case "Saturday" : System.out.println("The Weeknum is :"+7); break;
		default : System.out.println("Invalid Weekname");
		
		}
				
				
		
		

	}

}
