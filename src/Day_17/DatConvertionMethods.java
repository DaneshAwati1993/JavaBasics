package Day_17;

public class DatConvertionMethods {

	public static void main(String[] args) {


		//String ----> int
		
		//String s="Welcome";		//cannot convert to int
		/*
		String s1="10";
		String s2="20";
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));
		*/
		
		//String ---->double
		/*
		String s1="10.5";
		String s2="20.0";
		System.out.println(Double.parseDouble(s1)+Double.parseDouble(s2));
		*/
		
		//String ----> boolean
		/*
		String s="true";			//Other than true if we pass any String data it will return  as false
		System.out.println(Boolean.parseBoolean(s));
		*/
		
		//int,double,boolean,char ----> String
		
		int a=10;
		double d=10.5;
		char c='A';
		boolean b=true;
		
		String s=String.valueOf(a);
		System.out.println(s);
		
		String s1=String.valueOf(b);
		System.out.println(s1);
		
		String s2=String.valueOf(c);
		System.out.println(s2);
		
		String s3=String.valueOf(d);
		System.out.println(s3);
		
		

	}

}
