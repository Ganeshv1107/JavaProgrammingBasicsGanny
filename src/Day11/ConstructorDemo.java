package Day11;

public class ConstructorDemo {
	
	int x,y;
	
	String a ,b;
	
	ConstructorDemo()//Default Constructor
	{
		x=20;
		y=40;
	}
	
	void sum()
	{
		System.out.println(x+y);
	}
	
	ConstructorDemo(int a,int b)
	{
		x=a;
		y=b;
		
	}
	

	public static void main(String[] args) {
		
		ConstructorDemo c = new ConstructorDemo();
		c.sum();
		
		ConstructorDemo z = new ConstructorDemo(40,50);
		z.sum();
		
		
		

	}

}
