package Day12;

public class polymorphism_method_Overloading {
	
	int a=10,b=20;
	
	void method()
	{
		System.out.println("Sum of a and b is: "+(a+b));
	}
	
	void method(String a,String b)
	{
		System.out.println(a+" "+b);
	}
	
	void method(char a, double b)
	{
		
		System.out.println(a+"  "+b);
		
	}
	
	void method(int x,int a)
	
	{
		System.out.println("Multiply of x and a value is: "+(x*a));
	}

	public static void main(String[] args) {
		
		polymorphism_method_Overloading m = new polymorphism_method_Overloading();
		
		m.method(50, 10);
		m.method('A', 150.567);
		m.method();
		m.method("Ganesh", "Ramu");

	}

}
