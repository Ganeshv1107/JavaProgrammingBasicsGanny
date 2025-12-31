package Day17;

public class WrapperClassDemo {
	
	

	public static void main(String[] args) {
		
		int i=10;
		double d = 10.546;
		char c ='a';
		boolean b =true;
		
		//converting primitive to object type -->Auto boxing concept
		
		Integer iobj =i;
		Double dobj =d;
		Character cobj=c;
		Boolean bobj=b;
		
		System.out.println(iobj);
		System.out.println(dobj);
		System.out.println(cobj);
		System.out.println(bobj);
		
		//convert object into primitive - Un-boxing 
		
		int intValue=iobj;
		
		System.out.println(intValue);
		
		
		//Scenario 1 -->String -->int,double,boolean,char(not possible](object)
		
		String s ="10";
		String s1="20";
		
		int sum = (Integer.parseInt(s)+Integer.parseInt(s1));
		
		System.out.println(sum);
		
		String x ="10.5";
		
	    String y="20.5";
	    
	    double add = (Double.parseDouble(x)+Double.parseDouble(y));
	    
	    System.out.println(add);
	    
	    
	    //scenario 2- int,double,boolean,char -->String
	    
	    int z=100;
	    
	    String f = String.valueOf(z);
	    
	    System.out.println(f);
	    
		
		
		
		

	}

}
