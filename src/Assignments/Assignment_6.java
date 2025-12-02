package Assignments;

public class Assignment_6 {

	public static void main(String[] args) {
		
		//Assignment 1 : Find the Sum of array 
		/*
		 
		int a[]= {1,2,3,4,5};   ///Sum=15
		
		int sum=0;
		
		//Normal for Loop : 
		/*
		
		for (int i=0; i<=a.length-1;i++)
		{
			sum=sum+a[i];
		}
			System.out.println("The sum of array is :" +sum);
		
		*/
		
		//Enhance for loop:
	
		/*
		for (int value:a)
		{
			sum=sum+value;
		}
		System.out.println("The sum of array is :" +sum);
		
		*/
		
		//Assignemnt 2 : Print Even and Odd number from the Array
		
		
		int a[]= {1,2,3,4,5,6};
		
		//Normal For loop : 
		/*
		//Extract EVen number : 
		System.out.println("Even number from the array............. ");
		for (int i=0; i<=a.length-1;i++)
		{
			if (a[i]%2==0)
			{
				System.out.println(a[i]);
			}
		}
		System.out.println("Even number from the array............. ");
		for (int i=0; i<=a.length-1;i++)
		{
			if (a[i]%2!=0)
			{
				System.out.println(a[i]);
			}
		}
		*/
		
		//Enhance for Loop : 
		
		for (int value : a)
		{
			if (value %2==0)
				System.out.println(value);
		}
		
		for (int value : a)
		{
			if (value %2!=0)
				System.out.println(value);
		}
			

	}

}
