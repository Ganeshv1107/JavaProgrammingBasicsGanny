package Day20;

import java.util.HashMap;

public class HashMapDemo {

	public static void main(String[] args) {
		//Declaration
		
		HashMap <Integer,String> hm = new HashMap<Integer,String>();
		
		hm.put(101, "Ganesh");
		hm.put(102, "John");
		hm.put(103, "Ganesh");
		hm.put(104, "siva");
		
		System.out.println("The size of the hashmap is: "+hm.size());
		
		hm.remove(103);
		
		System.out.println("All the keys from hashmap: "+hm.keySet());
		
		System.out.println("values in hashmap: "+hm.values());
		
		
		
		for(int k: hm.keySet())
		{
			System.out.println(k+"  "+hm.get(k));
		}

	}

}
