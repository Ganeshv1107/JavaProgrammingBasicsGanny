package Day7;

import java.util.Arrays;

public class SortingAnArray {

	public static void main(String[] args) {
		//Using Built in method
		
		int a[] = {25,20,40,30,22,35,13,18};
		
		System.out.println("Before sorting "+Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("After sorting: "+Arrays.toString(a));

	}

}
