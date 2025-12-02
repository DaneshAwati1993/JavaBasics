package Day_9;

public class ReverseAString {

	public static void main(String[] args) {
		
		
		//Approach 1 : length() , charAt()
		
		String s="Welcome";
		
		
		String rev="";
		
		/*
		for (int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		System.out.println("Reverse of the String : "+rev);
		
		*/
		
		//Approach 2 : Without using string 
		/*
		
		char a[]=s.toCharArray();
		
		for(int i=a.length-1;i>=0;i--)
		{
			rev=rev+a[i];
		}
		System.out.println("Reverse of the String : "+rev);
		*/
		
		//Approach 3 : Using stringbuffer class
		/*
		
		StringBuffer sb=new StringBuffer("Welcome");
		System.out.println("Reverse String is :" +sb.reverse());
		
		*/
		
		//Approach 3 : Using stringbuilder class
		
		StringBuilder sbl=new StringBuilder("Welcome1234");
		System.out.println("Reverse String is :" +sbl.reverse());

	}

}
