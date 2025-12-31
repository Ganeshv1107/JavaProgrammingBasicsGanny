package Day13;

//Encapsulation concept 

public class Account_main {

	public static void main(String[] args) {
		
		Account acc = new Account();
		
		acc.setAccno(103);
		acc.setName("ganesh");
		acc.setAmount(1450.5467);
		System.out.println(acc.getAccno());
		System.out.println(acc.getAmount());
		System.out.println(acc.getName());
		

	}

}
