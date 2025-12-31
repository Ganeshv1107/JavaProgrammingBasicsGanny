package Day17.pack2;

import Day17.pack1.Test1;

public class Test3 extends Test1{
	
	void protectedmethod()
	{
		m1();
		System.out.println(x);
	}

	public static void main(String[] args) {
		
		Test3 test = new Test3();
		test.protectedmethod();
		
		

	}

}
