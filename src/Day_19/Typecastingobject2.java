package Day_19;

class Animal{}

class Dog extends Animal{}
class Cat extends Animal{}

public class Typecastingobject2 {

	public static void main(String[] args) {

		//Role 1 : Conversation is valid or not :
		//The C and D should be have relationship called parent to child or child to aprent
		
		//Cat ----> A,  ct---->b, (Cat)----> C, an----> D
		
		//Animal an = new Dog();
		//Cat ct = (Cat) an;			//Valid as per Role 1
		
		
		//Dog dg= new Dog();
		//Cat ct= (Cat) dg;			//In-Valid as per Role 1
		
		//Role 2 : Assignemnt is valid or not
		//C must be either  same or child of  A 
		
		//Animal an = new Dog();
		//Cat ct = (Cat) an;			//Valid as per Role 2
		
		//Animal an = new Dog();
		//Cat ct = (Dog) an;			//In-Valid as per Role 2
		
		
		//Role 3 : Underlying object type of D must be  either same or child of C
		
		//Animal an = new Dog();
		//Cat ct = (Cat) an;			//In-Valid as per Role 3
		
		
		//Role 1, Role 2, Role 3
		
		Animal an = new Dog();
		Dog dg = (Dog) an;				//Role-1, Role-2, Role-3 ---> satified, 
		
	}

}
