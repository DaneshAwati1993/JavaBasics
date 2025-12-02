package Assignments;

import java.util.Scanner;

public class AssignmentDay_5 {
	
	public static void main (String[] args)
	{
		//Example 1 : Reverse Number (% / = operator)
		//inut 1234
		//Output 4321
		/*
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number : ");
		
		int num=sc.nextInt();
		*/
		//Method 1 : Using Algorithm
	
		int num=1234;
		
		int rev=0;
		
		while (num!=0)
		{
			rev = rev*10 + num%10;
			num=num/10;
		}
		System.out.println(rev);
		
		
		
		//Method 2 : Using String buffer class
		/*
		StringBuffer sb=new StringBuffer(String.valueOf(num));
		StringBuffer rev= sb.reverse();
	
		System.out.println("Reverse number is : " +rev);
		*/
		
		//Method 3 : Using String builder class
		
		/*
		StringBuilder sbl=new StringBuilder();
		sbl.append(num);
		StringBuilder rev=sbl.reverse();
				
		System.out.println("Reverse number is : " +rev);
		
		*/
		
		//Example 2 : Palidrom number 121
		
		/* 
		
		int org_num=num;
		
		int rev=0;
		
		while (num!=0)
		{
			rev = rev*10 + num%10;
			num=num/10;
					
		}
		System.out.println("Reverse number is : "+rev);
		
		if (org_num==rev)
		{
			System.out.println("Enter number is Palidrom Numer");
		}
		else 
		{
			System.out.println("Enter number is Non-Palidrom Numer");
		}
				*/
				
		
		
		// Example 3 : Count number of digits in number
		// input 1234567
		//output 7
		
		/*
		int count=0;
		 while (num>0)
		 {
			 num=num/10;
			 count++;
					 
		 }
		 System.out.println("The Number of digits : "+count);
				
				*/
		
		
		//Example 4 : count even and odd numbers
		//23456
		
		/*
		
		int even_count=0;
		int odd_count=0;
		 while (num>0)
		 {
			 int rem=num%10;
			 
			 if (rem%2==0)
			 {
				 even_count++;
			 }
			 else 
			 {
				 odd_count++;
			 }
			 num=num/10;
			
					 
		 }
		 System.out.println("The Number of digits : "+even_count);
		 System.out.println("The Number of digits : "+odd_count);
		
		*/
		
		//Example 5 : Find Sum of digits in the number 
		//1234 ---- 10
		/*
		int sum=0;
		
		while (num>0)
		{
			sum=sum+num%10;
			num=num/10;
					
		}
		System.out.println("The sum of digits is :" +sum);
		*/		
		
	}

}
