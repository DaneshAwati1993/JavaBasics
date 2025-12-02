package Day_12;

public class OverloadingMain {
	
	void main(int x)
	{
		System.out.println(x);
	}
	
	void main(String s)
	{
		System.out.println(s);
	}
	
	void main(String s1, String s2)
	{
		System.out.println(s1+s2);
	}

	public static void main(String[] args) {
		
		OverloadingMain ov=new OverloadingMain();
		
		ov.main(100);
		ov.main("Danesh");
		ov.main("Hello ", "Danesh");

	}

}
