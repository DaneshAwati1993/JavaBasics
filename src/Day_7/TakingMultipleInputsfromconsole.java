package Day_7;
import java.util.Scanner;

public class TakingMultipleInputsfromconsole {

	public static void main(String[] args) {


		Scanner sc=new Scanner(System.in);
		
		//Example 1: 
		
		/*
		System.out.println("Enter 1st Number : ");
		int num1=sc.nextInt();
		
		System.out.println("Enter 2nd Number : ");
		int num2=sc.nextInt();
		
		System.out.println("Additon of 2 numbers : " +(num1 + num2));
		
		*/
		
		//Example 2 : 
		
		System.out.println("Enter your Name : ");
		String name=sc.next();
		System.out.println("Your Name is : "+name);

		System.out.println("Enter your age : ");
		int age=sc.nextInt();
		System.out.println("Your Name is : "+age);

		
		System.out.println("Enter unknown value : ");
		Object value=sc.next();
		System.out.println("Your Name is : "+value);
		
	}

}
