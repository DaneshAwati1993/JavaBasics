package Day_18;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class CheckedExceptions {

	public static void main(String[] args) throws InterruptedException, FileNotFoundException {


		System.out.println("program is Started..........");
		System.out.println("program is inprogress..........");
		
		Thread.sleep(5000);
		
		FileInputStream file=new FileInputStream("D:\\taxt.txt");
		/*
		try
		{
		Thread.sleep(5000);
		}
		catch(InterruptedException e)
		{
			
		}
		*/
		
		System.out.println("program is finished..........");
		System.out.println("program is exited..........");

	}

}
