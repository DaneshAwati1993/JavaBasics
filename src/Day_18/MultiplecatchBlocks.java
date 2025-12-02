package Day_18;

public class MultiplecatchBlocks {

	public static void main(String[] args) {



		System.out.println("Enter a Number : ");
		String s=null;
		
		try
		{
			System.out.println(s.length());
		}
		/*
		catch(ArithmeticException e)
		{
			System.out.println("Handled Exception..");
			System.out.println(e.getMessage());
		}
		catch(NullPointerException e)
		{
			System.out.println("Handled Exception..");
			System.out.println(e.getMessage());
		}
		catch(NumberFormatException e)
		{
			System.out.println("Handled Exception..");
			System.out.println(e.getMessage());
		}
		*/
		
		catch(Exception e)
		{
			System.out.println("Handled Exceptions..");
			System.out.println(e.getMessage());
		}
		
		System.out.println("Programm Finished..");
	}

}
