package Day_3;

public class TernaryOperator {

	public static void main(String[] args) {


		//var=exp ?  result1 : result2 ;
		
		//Example 1 
		
		int a=200, b=100;
		
		
		int x= (a>b)? a: b;
		
		System.out.println(x);
		
		int y= (a<b)? a: b;
		
		System.out.println(y);
		
		
		
		//Example 2 
		
		int c=(1==1)? 100:200;
		
		System.out.println(c);
		
		
		int d=(1==2)? 100:200;
		System.out.println(d);
		
		
		
		//Example 3
		
		//int person_age=35;
		int person_age=25;
		
		String res=(person_age>=18)? "Eligible" : "Not-Eligible";
		
		System.out.println(res);

	}

}
