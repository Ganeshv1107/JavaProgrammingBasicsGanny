package Day12;

public class call_By_Reference {
                   int number;
                   
                   void m2(call_By_Reference t)
                   {
                	  t.number=t.number+10;
                	  System.out.println("The number in the method is: "+t.number);
                   }
	
	public static void main(String[] args) {
		
		call_By_Reference test = new call_By_Reference();
		
		test.number=100;
		System.out.println("value before method: "+test.number);
		test.m2(test);
		
		System.out.println("value after method is : "+test.number);
		

	}

}
