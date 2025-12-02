package Assignments;

import java.util.Arrays;

public class Assignemnt_Day_7 {

	public static void main(String[] args) {
		
		//Example 1 : Sorting Element using loops 
		
		int a[]= {50,20,40,10,100}; //10,20,40,50,100
		
		System.out.println("Array Before sorting.....:" + Arrays.toString(a));
		
		int n=a.length;
		
		for (int i=0; i<n-1;i++) //Number of passes
		{
			for (int j=0;j<n-1;j++) //Number of Iterations
			{
				if (a[j]>a[j+1])
				{
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println("Array Before sorting.....:" + Arrays.toString(a));
		
		//Example 2 : Find missing numbers in Array 
		
		int b[]= {1,4,5,3,6,7,2,9,10};  //number should be in range && should not be duplicated
		
		int sum1=0;
		int sum2=0;
		
		for (int i=0;i<b.length;i++)
		{
			sum1=sum1+b[i];
		}
		System.out.println("Sum of Elements of Array :" +sum1);
		
		for (int i=1;i<=10;i++)
		{
			sum2=sum2+i;
		}
		System.out.println("Sum of range :" +sum2);
		
		System.out.println("Missing number in Array :"+(sum2-sum1));
		
		//Example 3 : Find Largest number in Array
		
		int max=a[0];
		
		for (int i=1;i<a.length;i++)
		{
			if (a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("The Largest number in the Array is :" +max);
		//Example 4 : Find Samllest number in Array
		int min=a[0];
		
		for (int i=1;i<a.length;i++)
		{
			if (a[i]<min)
			{
				min=a[i];
			}
		}
		System.out.println("The Largest number in the Array is :" +min);
		

	}

}
