package Day_18;

import java.util.Scanner;

public class Exceptions {

	public static void main(String[] args) {


		System.out.println("programm is Started......");
		
		Scanner sc=new Scanner(System.in);
		
		//Example 1 
		/*
		System.out.println("Enter a Number : ");
		int num=sc.nextInt();
		
		System.out.println(100/num);		//ArithmeticException
		 */
		
		//Example 2 
		/*
		int a[]=new int[5];
		System.out.println("Enter the Positions(0-4) : ");
		int pos=sc.nextInt();
		
		System.out.println("Enter a Value : ");
		int value=sc.nextInt();
		
		a[pos]=value;					//ArrayIndexOutOfBoundsException
		
		System.out.println(a[pos]);
		
		*/
		
		//Example 3
		/*
		String s="Welcome";				//NumberFormatException
		int num=Integer.parseInt(s);
		System.out.println(num);
		*/
		
		//Example 4 
		
		String s=null;				
		System.out.println(s.length());	//NullPointerException
				
		
		System.out.println("programm is Completed......");
		System.out.println("programm is Exited......");
		
		
		
		
		

	}

}
