package Day_5;

public class ForLoop {

	public static void main(String[] args) {


		//Example 1 : Print 1 to 10 number
		
		/*
		for (int i=1; i<=10; i++)
		{
			System.out.println(i);
		}
		*/
		//Example 2 : Print 10 to 1 number
		/*
		for (int i=10; i>=1; i--)
		{
			System.out.println(i);
		}
		*/
		
		//Example 3: Even number print 1 to 10 
		
		/*
		for (int i=2; i<=10; i+=2)
		{
			System.out.println(i);
		}
		
		*/
		
		//Example 3 : print 1 to 10 with even or odd
		
		for (int i=1; i<=10; i++)
		{
			if (i%2!=0)
			{
				System.out.println(i+ " is Odd");
			}
			else 
			{
				System.out.println(i+ " is Even");
			}
		}

	}

}
