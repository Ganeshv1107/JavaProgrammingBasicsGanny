package Day7;

import java.util.Scanner;

public class NoOfDuplicatesInArray {

	public static void main(String[] args) {
		int a[]= {10,20,10,10,30,40,50,40,30};
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter the number you want to find duplicate");
		
		int num = sc.nextInt();
		
		int count = 0;
		
//		for(int value :a)
//		{
//			if(value==num)
//			{
//				count++;
//			}
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==num)
				{
					count++;
				}
			
		}
		System.out.println("Number of duplicate in an array is : "+count);
		
		

	}

}
