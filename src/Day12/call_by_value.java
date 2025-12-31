package Day12;

public class call_by_value {
	
	void m1(int number)
	{
		number=number+10;
		System.out.println("Value in the method is: "+number);
	}
	

	public static void main(String[] args) {
		
		call_by_value val = new call_by_value();
		int number = 200;
		System.out.println("before method the number is: "+number);
		val.m1(number);
		System.out.println("After method the number is: "+number);
		

	}

}
