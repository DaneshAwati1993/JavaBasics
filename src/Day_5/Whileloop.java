package Day_5;

public class Whileloop {

	public static void main(String[] args) {


		//Emaple Print 1 to 10 numbers
		
		/*
		int i=1;   //initialization
		
		while(i<=10)   //Condition
		{
		System.out.println(i);
		i++;			//increment
		}
		*/
		
		//Print Hello message 10 times
		
		/*
		int i=1;
		
		while (i<=10)
		{
			System.out.println("Hello");
			i++;
		}
		*/
		
		//Example 3 : Print Even number from 1 to 10
		
		//Approach 1 : 
		/*
		int i=2;
		
		while (i<=10)
		{
			System.out.println(i);
			i+=2;
		}
		*/
		//Approach 2 : 
		
		/*
		int i=1;
		while (i<=10)
		{
			if(i%2==0)
				System.out.println(i);
				i++;
		}
		*/
		
		//Example 4 : Print 1 to 10
		
		/*
		int i=1;
		
		while (i<=10)
		{
			if(i%2==0)
			{
				System.out.println(i+ " Even");
			}
			else
				System.out.println(i+ " Odd");
			i++;
		}
		*/
		
		//Example 5 : Print 10 to 1 Numbers
		
		int i=10;
		
		while (i>=1)
		{
			System.out.println(i);
			i--;
		}
				
		

	}

}
