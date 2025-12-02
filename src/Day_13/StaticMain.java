package Day_13;

public class StaticMain {

	public static void main(String[] args) {

			//1. Static methods can access static stuffs directly .
			
			System.out.println(StaticMethod.a);
			StaticMethod.m1();
			
			
			//System.out.println(b);	//Cannot access b is non-static variable
			//m2();						//Cannot access m2 is non-static method
			
			//2. Static methods  can access non-static stuff through object
			
			StaticMethod st=new StaticMethod();
			
		
			System.out.println(st.b);
			st.m2();
			
					
			st.m();



	}

}
