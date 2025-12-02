package Day_11;

public class Greetingsmain {

	public static void main(String[] args) {
		
		Greetings gr=new Greetings();
		
		gr.m1();		//1
		
		String s=gr.m2();			//2
		System.out.println(s);		//2
		System.out.println(gr.m2()); //2
		
		
		gr.m3("Danesh");			//3
		
		System.out.println(gr.m4("Danesha"));  //4
		
		


	}

}
