package Day_18;

public class FinallyBlock {

	public static void main(String[] args) {


		String s="Welcome";
		
		try
		{
			System.out.println(s.length());
		}
		catch(NullPointerException e)
		{
			System.out.println("catch block Handled Exceptions..");
			System.out.println(e.getMessage());
		}
		finally
		{
			System.out.println("You entered into finally block....");
		}
		System.out.println("Programm Finished..");

	}

}
