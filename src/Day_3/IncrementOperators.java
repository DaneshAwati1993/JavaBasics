package Day_3;

public class IncrementOperators {

	public static void main(String[] args) 
	
	{
		
		//++ Incremental operator
		
		// Case-1
		/*
		int a=10;
		
		System.out.println(a);
		
		a++;      //a=a+1;
		
		System.out.println(a);
		*/
		
		// Case-2  Post increment 
		
		/*
		int a=10;
		int res=a++;
		System.out.println(res);
		System.out.println(a);
		*/
		
		// Case-3  Pre increment 
		
		int a=10;
		int res=++a;
		System.out.println(res);
		System.out.println(a);

	}

}
