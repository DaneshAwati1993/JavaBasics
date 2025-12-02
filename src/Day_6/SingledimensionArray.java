package Day_6;

public class SingledimensionArray {

	public static void main(String[] args) {

		//Declaring array
		
		//Approach 1 : 
		
		/*
		int a[]=new int[5];
		
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		a[5]=600;
		
		*/
		
		//Approach 2 : 
		
		int a[] = {100,200,300,400,500,600};
		
		//Read the element from an Array: 
		
		System.out.println(a[2]);
		
		//Find length of an Array 
		
		System.out.println("Length of an Array :" +a.length);
		
		//Read all element 
		
		//Normal Loop : 
		/*
		for (int i=0; i<=a.length-1; i++)
		{
			System.out.println(a[i]);
		}
		*/
		
		//Enhanced for loop : 
		
		for (int x : a)
		{
			System.out.println(x);
		}

	}

}
