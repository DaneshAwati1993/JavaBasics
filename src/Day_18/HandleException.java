package Day_18;

import java.util.Scanner;

public class HandleException {

	public static void main(String[] args) {
System.out.println("programm is Started......");
		
		Scanner sc=new Scanner(System.in);
		
		//Example 1 
		
		System.out.println("Enter a Number : ");
		int num=sc.nextInt();
		
		try
		{
		System.out.println(100/num);	
		}
		catch(ArithmeticException e)
		{
			System.out.println("Invalid data...");
		}
		System.out.println("programm is Completed......");
		System.out.println("programm is Exited......");
	}

}
