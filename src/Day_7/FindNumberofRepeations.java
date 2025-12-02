package Day_7;

public class FindNumberofRepeations {

	public static void main(String[] args) {
		
		int a[]= {10,20,30,10,30,50,30,70,30,20,40,30,70};
		
		int num=30;
		int count=0;
		
		/*
		for (int value:a)
		{
			if(value==num)
			{
				count++;
			}
		}
		
		System.out.println("The count of number :" +count);
		
		*/
		
		//Method 2 
		
		for (int i=0;i<=a.length-1;i++)
		{
			if(a[i]==num)
			{
				count++;
			}
		}
		System.out.println("The count of number :" +count);		

	}

}
