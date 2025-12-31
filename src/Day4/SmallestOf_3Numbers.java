package Day4;

import java.util.Scanner;

public class SmallestOf_3Numbers {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the  numbers");
		int a = s.nextInt();
		int b= s.nextInt();
		int c = s.nextInt();
		
		if((a<b)&&(a<c))
		{
			System.out.println("A is the smallest number");
		}
		else if((b<a)&&(b<c))
		{
			System.out.println("B is smallest number");
		}
		else
		{
			System.out.println("C is smallest number");
		}
       s.close();
	}

}
