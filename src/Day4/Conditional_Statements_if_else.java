package Day4;

import java.util.Scanner;

public class Conditional_Statements_if_else {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the person age: ");
		
		int personAge =s.nextInt();
		if(personAge>=18)
		{
			System.out.println("Person is eligible for vote");
		}
		
		else
		{
			System.out.println("Not eligible for vote ");
		}
		
	    s.close();

	}

}
