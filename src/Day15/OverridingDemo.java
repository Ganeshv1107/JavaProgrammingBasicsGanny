package Day15;

//overriding- same method in any class but body should be change.

class Bank
{
	
	double display()
	{
		return 8.5;
	}
	
	double display(double x, double y)
	{
		return 14.5;	
	}
}

class SBI extends Bank
{
	
	double display()
	{
		return 10.5;
	}
}

class HDFC extends SBI
{
	double display()
	{
		return 12.5;
	}
}

public class OverridingDemo {
	
	

	public static void main(String[] args) {
		
		HDFC hd = new HDFC();
		System.out.println(hd.display());
		
	

	}

}
