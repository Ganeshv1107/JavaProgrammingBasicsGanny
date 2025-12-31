package Day9;

import java.util.Arrays;

public class ReverseAString {

	public static void main(String[] args) {
		String a="Ganesh";
		String rev ="";
		//method 1
		/*for(int i=a.length()-1;i>=0;i--)
		{
			rev=rev+a.charAt(i);
		}
		
		System.out.println("After reversing the string value is: "+rev);
*/
		
		//method 2
		
		/*char[] b = a.toCharArray();
		System.out.println(Arrays.toString(b));
		
		for(int i=b.length-1;i>=0;i--)
		{
			rev =rev+b[i];
		}
		
		System.out.println(rev);
		*/
		
		//using string buffer and string builder
		
		StringBuffer c= new StringBuffer("welcome");
		System.out.println(c.reverse());
	}

}
