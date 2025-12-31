package Day16;

interface Shape
{
	 int length = 10;
	 
	 int width=20;
	 
	 void circle();
	 
	 default void square()
	 {
		 System.out.println("This is a square method");
		 
	 }
	 
	 static void rectangle()
	 
	 {
		 System.out.println("This is rectangle method ");
	 }
}

public class interfaceDemo implements Shape {
	
	public void circle()
	{
		System.out.println("This is a circle abstract method");
	}
	
	void Triangle()
	{
		System.out.println("This is a triangle method ");
	}

	public static void main(String[] args) {
		
		//scenario 1
		
		interfaceDemo id = new interfaceDemo();
		id.circle();;
		id.square();
		Shape.rectangle();
		
		System.out.println(Shape.length+Shape.width);
		
		System.out.println("please see the below output for another scenario");
		System.out.println("-------------------------------------------------");
		
		//Scenario 2
		
		Shape sh = new interfaceDemo();
		
		sh.circle();
		sh.square();
		Shape.rectangle();

	}

}
