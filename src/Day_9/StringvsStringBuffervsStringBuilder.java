package Day_9;

public class StringvsStringBuffervsStringBuilder {

	public static void main(String[] args) {

		//Immutable : Cannot Change

		//String : 
		
		/*
		
		String s="Welcome";
		s.concat("To Java");
		System.out.println(s);					//Welcome ---Immutable cannot change 
				
		*/

		//Mutable : Can be changed
		
		//StringBuffer Method : 
		/*
		
		StringBuffer sb=new StringBuffer("Welcome");
		sb.append(" to Java");
		System.out.println(sb);
		
		*/
		
		//StringBuilder Method : 

				
		StringBuilder sbl=new StringBuilder("Welcome");
		sbl.append(" to Java");
		sbl.append(" 1234");
		System.out.println(sbl);
				
		
	}

}
