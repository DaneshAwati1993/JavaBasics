package Day_7;

public class SearchingElementinArray {

	public static void main(String[] args) {
		
		int a[] = {10,20,30,40,50,30,30} ;
		
		int b[][]= {{10,20},{30,40},{50,60}};
		
		int Search_Element = 10;
		
		boolean status=false;   //false --- not found
		
		/*
		for (int i=0; i<=a.length-1;i++)
		{
			if ( a[i]==Search_Element)
			{
				System.out.println("Element found");
				status=true;
				break;
			}
			
		}
		if (status==false)
		System.out.println("Element not found");
		
		*/
		
		//Enhanced For loop : 
		/*
		for (int x:a)
		{
			if ( x==Search_Element)
			{
				System.out.println("Element found");
				status=true;
				break;
			}
			
		}
		if (status==false)
		System.out.println("Element not found");
		
		*/
		
		//2-Dimensional Arrays
		
		for (int arr[]:b)
		{
			for(int y:arr)
			{
				if(y==Search_Element)
				status=true;
				break;
			}
			
			System.out.println("Element found");
		}
		if (status==false)
		System.out.println("Element not found");
	}

}
