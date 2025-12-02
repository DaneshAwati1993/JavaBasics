package Assignments;

public class Check_String_is_polidram_or_not {

	public static void main(String[] args) {

		//Assignemnt 1 : Check String is polidram or not
		
		String s ="MADAM";
		
		String s1="Welcome";
				
		String rev="";
				
		System.out.println("String value before reversal :"+s);
				
		for (int i=s.length()-1;i>=0;i--)
			{
				rev=rev+s.charAt(i);
			}
			System.out.println("String value before reversal :"+rev);
				
		if (s.equals(rev))
			{
				System.out.println("Given Values is Polidrom String");
			}
		else
			{
				System.out.println("Given Values is Non-Polidrom String");
			}

	}

}
