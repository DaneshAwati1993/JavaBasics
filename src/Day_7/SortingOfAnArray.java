package Day_7;

import java.util.Arrays;

public class SortingOfAnArray {

	public static void main(String[] args) {


		int a[]= {100,600,500,700,200,900};
		
		System.out.println("Before Sorting ...........");
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("After Sorting ...........");
		System.out.println(Arrays.toString(a));

	}

}
