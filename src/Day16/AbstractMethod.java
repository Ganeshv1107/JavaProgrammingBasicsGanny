package Day16;

abstract class m1
{
	abstract void x();
	
	void location(String x)
	{
		System.out.println(x);
	}
}

public class AbstractMethod extends m1{
	@Override
	void x() {
		System.out.println("This is an example of abstract method");
		
	}

	public static void main(String[] args) {
		AbstractMethod abs = new AbstractMethod();
		abs.x();
		abs.location("Chennai");

	}

	

}
