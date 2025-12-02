package Day_19;

//Upcasting --- Convert value from smaller to larger

//int --->long
//float --->double

//Downcasting --- Convert value from larger to smaller

//long --->int
//double --->float

public class TypeCastingConcepts {

	public static void main(String[] args) {


		//upcasting : automatic  smaller ---> larger
		
		/*
		int intvalue=100;
		long longvalue=intvalue;
		System.out.println(longvalue);
		*/
		/*
		float floatvalue=10.5F;
		double doublevalue=floatvalue;
		System.out.println(doublevalue);
		*/
		
		//downcasting : manually    larger ---> smaller
		/*
		long longvalue=10000;
		int intvalue=(int)longvalue;
		System.out.println(intvalue);
		
		double doublevalue=125.55;
		float floatvalue=(float)doublevalue;
		System.out.println(floatvalue);
		*/
		
		//Example 1 
		/*
		int i=100;
		double d=i;					//upcasting
		
		System.out.println(d);
		*/
		
		//Example 2
		
		double d=10.5;
		int i=(int)d;				//downcasting
		System.out.println(i);
		

	}

}
