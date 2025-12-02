package Day_6;

public class TwoDimensionalArray {

	public static void main(String[] args) {

		//Declaring array 
		
		//Approach 1 : 
		/*
		int a[][] = new int[3][2];
		
		a[0][0]=100;
		a[0][1]=200;
		a[1][0]=300;
		a[1][1]=400;
		a[2][0]=500;
		a[2][1]=600;
		
		*/
		
		//Approach 2 : 
		
		int a[][] = { {100,200,300},{300,400,500},{500,600,700},{600,700,800}	};
		
		/*
		//lentgh of Rows 
		
		System.out.println("lentgh of rows :"+a.length);
		
		
		//lentgh of Columns 
		
		System.out.println("lentgh of Column :"+a[0].length);
		
		
		//Read single value from an Array : 
		
		System.out.println(a[3][2]);
		
		*/
		
		//Read all data from the Array : 
		/*
		 
		for (int r=0; r<=a.length-1;r++)
		{
			for (int c=0; c<=a[r].length-1;c++)
			{
				System.out.print(a[r][c]+"  ");
			}
			System.out.println();
		}
		
		*/
		
		//Enhanced for loop : 
		
		for (int arr[]:a)
		{
			for(int x:arr)
			{
				System.out.print(x+"  ");
			}
			
			System.out.println();
		}

	}

}
