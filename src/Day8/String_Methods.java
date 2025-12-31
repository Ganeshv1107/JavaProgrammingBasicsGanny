package Day8;

public class String_Methods {

	public static void main(String[] args) {
		
		String s= new String("Siva  Sankar");
		
		//length() - to find out the length of the string 
		int length = s.length();
		
		System.out.println("The length of the string value is: "+length);
		
		String s1="priya";
		
		String conc = s1.concat(s);
		
		System.out.println(conc);
		
		//Three string concatination
		
		String s2= new String("vadivoo");
		
		
		System.out.println("the three string names are: "+s.concat(s1).concat(s2));
		
		//String t= s.trim();
		
		//System.out.println("After trimming the value of s is : "+t);
		
		
		//charAt - returns a character based on index
		
		char c = s.charAt(7);
		
		System.out.println(c);
		
		boolean check  = s2.contains("vo");
		
		System.out.println(check);
		
		String s3="GANESH";
		String s4="ganesh";
		
		boolean eq = s3.equals(s4);
		
		System.out.println(eq);
		
		boolean eqiq= s3.equalsIgnoreCase(s4);
		
		System.out.println(eqiq);
		
		
		String rep= s1.replace("priya", "Raji");
		
		System.out.println("after replacing the Value of S1 will be : "+rep);
		
		String substr = s2.substring(2, 4);
		
		System.out.println(substr);
		
		System.out.println(s3.substring(5));
		System.out.println(s4.toUpperCase());
		
		System.out.println( s3.toLowerCase());
		
		
		String x = "243@ganny#gmail.com";
		
		
		String[] first = x.split("@");
		
		System.out.println("First split of the value is: " +first[1]);
		
		String[] second = first[1].split("#");
		
		System.out.println("Second split value is: "+second[1]);
		
		//will have to discuss
		String[] Third = second[1].split(".");
		
		System.out.println("Third Value after split is : "+Third[0]);
		
		
         //System.out.println(( x.split("@")[1].split("#")[1].split(".")));
		
		
		
		
		

	}

}
