package Day14;

//single inheritance - one parent have one child only

	class A
	{
		int a;
		void display()
		{
			System.out.println(a);
		}
	}
	
	class B extends A
	{
		
		int b;
		void show(int b)
		{
			System.out.println(b);
		}
	}
	
	//multi -level inheritance - parent, child ,grand child
	
	class C extends B
	{
		
		int c;
		void show()
		{
			System.out.println(c);
		}
	}
	
	//hierarchial inheritance - one parent having multiple child

public class Inhertiancetypes {

	public static void main(String[] args) {
		
		/*B objb= new B();
		objb.a=100;
		objb.show(200);
		objb.display();
		*/
		
		C objc = new C();
		objc.show(100);
		

	}

}
