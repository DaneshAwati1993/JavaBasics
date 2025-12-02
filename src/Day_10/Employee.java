package Day_10;

public class Employee {

		//Variables 
		
		int eid;
		String ename;
		String job;
		int sal;
		
		//Methods
		void display()
		{
			System.out.println(eid);
			System.out.println(ename);
			System.out.println(job);
			System.out.println(sal);
		}
		
		
		public static void main(String[] args) {
			
			Employee emp1=new Employee();	//Object
			emp1.eid=101;
			emp1.ename="Danesh";
			emp1.job="Engineer";
			emp1.sal=10000000;
			emp1.display();
			
			
			Employee emp2=new Employee();	//Object 
			emp2.eid=1011;
			emp2.ename="Danesh1";
			emp2.job="Engineer1";
			emp2.sal=110000000;
			emp2.display();

	}

}
