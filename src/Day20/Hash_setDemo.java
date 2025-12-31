package Day20;

import java.util.ArrayList;
import java.util.HashSet;

public class Hash_setDemo {

	public static void main(String[] args) {
		//Declaration
		
		HashSet<Object> mySet= new HashSet<Object>();
		mySet.add("100");
		mySet.add(null);
		mySet.add("Ganesh");
		mySet.add("10.6");
		mySet.add("Ganesh");
		
		
		
		
		System.out.println("The value present in the Hashset is: "+mySet);
		
		//convert Hashet into arraylist 
		
		ArrayList<Object> a = new ArrayList<Object>(mySet);
		
		 Object b = a.get(1);
		 
		 System.out.println("The value is: "+b);
		

	}

}
