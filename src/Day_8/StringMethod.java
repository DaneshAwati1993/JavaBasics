package Day_8;

import java.util.Arrays;

public class StringMethod {

	public static void main(String[] args) {


		/*
		
		String s="Welcome";
		
		int i=s.length();
		
		//String s=new String("Welcome");
		
		//System.out.println(s);
		
		//Legth of String : 
		
		System.out.println("Entered String length is : "+s.length());
		
		System.out.println("Entered String length is : "+i);
		System.out.println("Entered String length is : "+"Welcome".length());
		
		*/


		//concat() : Joining STrings : 
		
		/*
		
		String s1 = "Welcome";
		String s2 = " To Java";
		String s3 = " Automation";
		
		System.out.println(s1+s2);
		System.out.println(s1.concat(s2));
		System.out.println(s1+s2+s3);
		System.out.println(s1.concat(s2).concat(s3));
		System.out.println(s1.concat(s2+s3));
		System.out.println("Welcome"+" To Java"+" Automation");
		System.out.println("Welcome".concat(" To Java"));
		
		*/
		
		//trim() : Remove spaces from right or left
		
		String s ="      Welcome   ";
		
		/*
		 
		System.out.println("Before trimming :" +s.length());
		System.out.println(s.trim());
		System.out.println("After Trimming :" +s.trim().length());
		
		*/
		
		//charAt() : Return character based on index
		
		s = "Welcome";
		
		/*
		System.out.println(s.charAt(5));
		
		*/
		
		//Contains() : returns true/false 
		
		/*
		 
		System.out.println(s.contains("Wel")); //true
		System.out.println(s.contains("come")); //true
		System.out.println(s.contains("Weme")); //false
		System.out.println(s.contains("WeLcome")); //false
		
		*/
		
		//equals(), equalsignorecase(),  -- compare strings
		
		String s1="Welcome";
		String s2="Welcome";
		String s3="welcome";
		
		/*
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s3));
		System.out.println(s1.equalsIgnoreCase("WeLcome"));
		
		*/
		
		//replace() -replace single/multiple(sequence) of characters in string
		
		s="Welcome to java selenium c## python";
		
		/*
		
		String s4=s.replace("e", "1");
		System.out.println(s4);
		System.out.println(s.replace('e','2'));
		System.out.println(s.replace("selenium", "Testing"));
		
		*/
		
		//substring() - Extract substring from main string 
		//starting index - 0
		//ending index - 1
		
		s="selENium";
		s1="SELEnium";
		
		/*
		
		System.out.println(s.substring(1,5));
		System.out.println(s.substring(0,3));
		
		*/
		
		//toUpperCase() , toLowerCase()
		
		/*
		
		System.out.println(s.toUpperCase());
		System.out.println(s1.toLowerCase());
		
		*/
		
		//split() - split the string into multiple parts based on delimeter
		
		s="abc@gmail.com";
		
		/*
		
		String a[]=s.split("@");
		System.out.println(a[0]);
		System.out.println(a[1]);
		
		System.out.println(Arrays.toString(a));
		
		*/
		
		//Example 1 : 
		
		String amount ="$15,20,55";
		
		System.out.println(amount.replace("$", "").replace(",", ""));
		
		//Example 2 
		
		s="abc,123@xyz";
		
		String arr1[]=s.split(",");
		System.out.println(Arrays.toString(arr1));
		
		String arr2[]=arr1[1].split("@");
		System.out.println(Arrays.toString(arr2));
		System.out.println(arr1[0]);
		System.out.println(arr2[0]);
		System.out.println(arr2[1]);
		
		//Example 3 : 
		
		String s5="abc 123 zyz";
		String arr3[]=s5.split(" ");
		
		System.out.println(Arrays.toString(arr3));
		System.out.println(arr3[0]);
		System.out.println(arr3[1]);
		
		// * % ^ & ( )  ----> These we cannot use as delimeters
		
		
		//Example 4 : 
		
		String name = "John Kenedy";
		
		System.out.println(name.contains("john"));
		System.out.println(name.replace('J','j').contains("john"));
		System.out.println(name.toLowerCase().contains("john"));
		
		

		





	}

}
