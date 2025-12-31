package Day20;

import java.util.ArrayList;
import java.util.Iterator;


public class ArrayListDemo {

	public static void main(String[] args) {
		//declaration
		
		ArrayList<Object> myList = new ArrayList<Object>();
		
		myList.add(100);
		myList.add(10.5);
		myList.add("welcome");
		myList.add(null);
		myList.add(100);
		
		System.out.println(myList);
		
		System.out.println(myList.size());
		
		myList.remove(4);
		
		System.out.println("After removing: "+myList);
		
		myList.add(4, "true");
		
		System.out.println("Update list: "+myList);
		
		myList.set(3, "Ganesh");
		
		System.out.println("After modifying: "+myList);
		
		System.out.println(myList.get(3));
		
		
		/*for(int i=0;i<myList.size();i++)
		{
			System.out.println(myList.get(i));
		}
		*/
		//using iterator - for collection
		
		Iterator<Object> it = myList.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		System.out.println(myList.isEmpty());
		
		myList.removeAll(myList);
		
		System.out.println("Now the value is "+myList);

	}

}
