package Day_5;

public class ContinueStatement {

	public static void main(String[] args) {


		//Exmaple 1 : 
		/*
		
		for (int i=1; i<=10; i++)
		{
			if (i==5)
			{
				continue;
			}
			
			System.out.println(i);
		}
		
		*/
		
		//Example 2 : 
		
		for (int i=1; i<=10; i++)
		{
			if (i==3 || i==6 || i==9)
			{
				continue;
			}
			System.out.println(i);
		}

	}

}
