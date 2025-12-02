package Day_9;

import java.util.Arrays;

public class String_Immutable_and_Mutable {

	public static void main(String[] args) {
		
		//Mutable : Can Change
		/*
		
		int a[]= {20,10,40,50,30};
		
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		
		*/
		
		//Immutable : Can Change
		
		String s=new String("Welcome");
		System.out.println(s);
		String ConcatString= s.concat("To Java");
		System.out.println(s);					//Welcome ---Immutable cannot change 
		System.out.println(ConcatString);

	}

}
