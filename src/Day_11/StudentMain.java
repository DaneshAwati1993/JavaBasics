package Day_11;

public class StudentMain {

	public static void main(String[] args) {

		//Student stu=new Student();
		
		//1. Using object reference Variables
		/*
		stu.sid=101;
		stu.sname="Danesh";
		stu.grad='A';
		
		stu.printStudentData();
		*/
		
		//2. Using Method
		/*
		stu.setStudentData(102, "Danesh", 'A');
		stu.printStudentData();
		
		*/
		
		//3. Using Constructor 
		
		Student stu=new Student(103,"Danesha",'A');
		stu.printStudentData();
		

	}

}
