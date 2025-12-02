package Day_12;

public class AdderMain {

	public static void main(String[] args) {


		Adder addobj=new Adder();
		
		addobj.sum();			//1
		
		addobj.sum(100, 200);	//2
		
		addobj.sum(50,10.50);	//3
		
		addobj.sum(24.5, 13); 	//4
		
		addobj.sum(10, 24, 21); 	//5
		

	}

}
