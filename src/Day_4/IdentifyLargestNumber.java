package Day_4;

public class IdentifyLargestNumber {

	public static void main(String[] args) {


		int a=400, b=500, c=600;
		
		if (a>b && a>c)
			System.out.println("Largest Number is :"+a);
		
		else if (b>c && b>a)
			System.out.println("Largest Number is :"+b);
		
		else
			System.out.println("Largest Number is :"+c);

	}

}
