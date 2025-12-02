package Day_12;

public class AccountMain {

	public static void main(String[] args) {

		Account acc=new Account();
		
		acc.setAccno(101);
		acc.setAmount(10000.50);
		acc.setName("Danesh");
		System.out.println(acc.getAccno());
		System.out.println(acc.getAmount());
		System.out.println(acc.getName());
		
		
	}

}
