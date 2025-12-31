package Day18;

class parent
{
	String s ="John";
	
	void m1()
	{
		System.out.println("This is method of parent m1");
	}
	
}

class child extends parent
{
	int i=100;
	
	void m2()
	{
		System.out.println("This is m2 method");
	}
}

public class TypingCastingObject {

	public static void main(String[] args) {
		//example 1
		
		/*child ch = new child();
		System.out.println(ch.i);
		ch.m1();
		
	
*/
		
		parent p = new parent();
		child  c = (child)p;
		
		c.m1();
		c.m2();
		
		
	}

}
