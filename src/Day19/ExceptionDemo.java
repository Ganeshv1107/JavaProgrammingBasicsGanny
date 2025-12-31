package Day19;

import java.util.Scanner;

public class ExceptionDemo {
	
	

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Program is started");
		
		//System.out.println("Enter the number");
		
		/*int num = sc.nextInt();
		
		try
		{
		System.out.println(100/num);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Number is zero so not giving output");
			System.out.println(e.getMessage());
		}
		*/
		
		int a[]= new int[4];
		System.out.println("Enter the position");
		
		int pos = sc.nextInt();
		
		System.out.println("Enter the value");
		int value = sc.nextInt();
		
		try
		{
		a[pos]=value;
		System.out.println(a[pos]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("out of bound value");
			System.out.println(e.getMessage());
		}
		
		System.out.println("program completed ");
		
	}

}
