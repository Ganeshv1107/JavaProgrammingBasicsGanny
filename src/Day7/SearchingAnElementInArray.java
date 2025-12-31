package Day7;

import java.util.Scanner;

public class SearchingAnElementInArray {

	public static void main(String[] args) {
		
		int a[]= {10,25,30,45,67,88};
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter the search number");
		
		int search_num =sc.nextInt();
		
		boolean status = false;
		
		
		
		for(int i=0;i<a.length;i++)
		{
			if(search_num==a[i])
			{
				System.out.println("Element is found");
				status =true;
				break;
			}
		}
		
		if(status==false)
		{
			System.out.println("element not found");
		}

	}

}
