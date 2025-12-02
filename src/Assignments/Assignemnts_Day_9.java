package Assignments;

import java.util.Scanner;

public class Assignemnts_Day_9 {

	public static void main(String[] args) {


		
		
		
		//Assignemnt 2 : Remove Junk and Special character from the string
		
		
		
		
		
		//Assignemnt 3 : Remove white spaces in string 
		/*
		
		String s3="W el c o  me";
		
		s3.replace(" ","");
		
		System.out.println(s3.replace(" ", ""));
			
		*/
		
		//Assignment 4 : Count the occurences of character in string
		/*
		
		String s4="aaabbghdhbdgdsghadajgahghaseffr";
		
		
		//Method 1 :
		int s4lb=s4.length();
		int s4la=s4.replace("h", "").length();
		System.out.println("Total_length :" +s4.length());
		System.out.println("Total_length without a :" +s4.replace("h", "").length());
		System.out.println("Number of occurence of a is :"+(s4.length()-s4.replace("h", "").length()));
		System.out.println("Number of occurence of a is :"+(s4lb-s4la));
		
		*/		
		
		//Assignemnt 5 : Counts words in a string
		
		
		System.out.println("Enter the word....: ");
		Scanner sc=new Scanner(System.in);
		String s6=sc.nextLine();		//Welcome to Java Danesh
		
		int count=1;
		
		for (int i=0;i<=s6.length()-1;i++)
		{
			if((s6.charAt(i)==' ') && (s6.charAt(i+1)!=' '))
			{
				count++;
			}
		}
		
		System.out.println("Number of words in the String :"+count);
		
		
	}

}
