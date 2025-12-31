package Day16;

public class MultipleInheritance implements I1,I2{
	
		public void m1() {
			System.out.println("This is m1 method");
		}
		
		public void m2()
		{
			System.out.println("This is m2 method");
		}


	public static void main(String[] args) {
		
		MultipleInheritance mp = new MultipleInheritance();
		mp.m1();
		mp.m2();
		System.out.println(mp.x);
		System.out.println(mp.y);
	

}
	
	}
