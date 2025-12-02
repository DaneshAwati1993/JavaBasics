package Day_3;

public class DecrementOperator {

	public static void main(String[] args) 
	
	{
		
		//-- Decremental operator
		
		// Case-1
		
		int a=10;
		
		System.out.println(a); //10
		
		a--;      //a=a-1;
		
		System.out.println(a);  //9
		
		
		// Case-2  Post Decrement 
		
	   
		int b=10;
		int res2=b--;
		System.out.println(res2);
		System.out.println(b);
	
		
		// Case-3  Pre Decrement 
		
		int c=10;
		int res3=--c;
		System.out.println(res3);
		System.out.println(c);
		

	}

}
