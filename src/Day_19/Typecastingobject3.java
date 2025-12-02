package Day_19;

// A B =(C) D;


public class Typecastingobject3 {

	public static void main(String[] args) {

		//Ex1:
		
		//Object o=new String ("Welcome");
		
		//StringBuffer sb= (StringBuffer) o;		//Role-1,Role-2 ----> pass Role-3---->Failed
		
		//Ex2:
		//String s=new String ("Welcome");
		
		//StringBuffer sb= (StringBuffer) s;			//Role-1 ----> Failed
		
		//Ex3 :
		//Object o=new String("Welcome");
		//StringBuffer sb=(StringBuffer) o;		//Role-1,Role-2 ----> pass Role-3---->Failed
		
		//Ex4 :
		//Object o=new String("Welcome");
		//StringBuffer sb=(String) o;				//Role-1 ----> passed, Role-2----> Failed
		
		//Ex5 :
		//String s=new String("Welcome");
		//StringBuffer sb=(String) s;				//Role-1 ----> passed, Role-2----> Failed
		
		//Ex6 :
		Object o=new String("Welcome");
		String s=(String) o;
		System.out.println(s);
		
		
		
		
	}

}
