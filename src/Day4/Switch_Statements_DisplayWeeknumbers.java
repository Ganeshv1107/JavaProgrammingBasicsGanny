package Day4;

import java.util.Scanner;

public class Switch_Statements_DisplayWeeknumbers {

	public static void main(String[] args) {
		
		Scanner s= new Scanner(System.in);
		
		System.out.println("Enter the Day name");
		
		String week = s.nextLine();
		
		
		
		switch(week)
		{
		case "Sunday" : System.out.println("week no 1");
		                break;
		case "Monday" : System.out.println("week no 2");
        				break;
		case "Tuesday" : System.out.println("week no 3");
        				break;
		case "Wednesday" : System.out.println("week no 4");
        				break;
		case "Thursday" : System.out.println("week no 5");
        				break;
		case "Friday" : System.out.println("week no 6");
        				break;
		case "Saturday" : System.out.println("week no 7");
        				break;
        default :System.out.println("Invalid week name/day name");
		}
		s.close();
		
	}

}
