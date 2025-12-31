package Day13;


//static keyword - if we want to create another class which is for main method then you have to call the staic method is like (classname.variablename/methodname
public class StaticKeyword {
	
	static String name="Ganesh";
	
	int a=20;
	
	static void m1()
	{
		System.out.println("This is static method of m1");
	}

	
	void m2()
	{
		System.out.println("This is non static method of m2");
	}
	public static void main(String[] args) {
		
		System.out.println(name);
		
		m1();
		
		StaticKeyword st = new StaticKeyword();
		int aVal = st.a;
		
		System.out.println(aVal);
		
		st.m2();

	}

}
