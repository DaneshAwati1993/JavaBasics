package Day_16;

public class C01 extends C2 implements I1, I2
{
	public void m1()
	{
		System.out.println(x);
	}
	public void m2()
	{
		System.out.println(y);
	}

	public static void main(String[] args) {
		
		C01 c1obj=new C01();
		
		c1obj.m1();
		c1obj.m2();
		c1obj.m3();
	}

}
