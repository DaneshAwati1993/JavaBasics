package Day_15;


class ABC
{
	void m1(int a)
	{
		System.out.println(a);
	}
	
	void m2(int b)
	{
		System.out.println(b);
	}
}

class XYZ extends ABC
{
	void m1(int a)								//OverRiding
	{
		System.out.println(a*a);
	}
	
	void m2(int b)								//OverRiding
	{
		System.out.println(b*b);
	}
	
	void m1(int a, int b)						//OverLoading
	{
		System.out.println(a+b);
	}
}

public class OverLoadingvsOverRiding {

	public static void main(String[] args) {


		XYZ xyzobj=new XYZ();
		 xyzobj.m1(10);
		 xyzobj.m2(20);
		 xyzobj.m1(10, 20);

	}

}
