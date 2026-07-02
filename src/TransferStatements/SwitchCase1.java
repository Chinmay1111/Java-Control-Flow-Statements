package TransferStatements;

import java.util.Scanner;

public class SwitchCase1
{
	public static void main(String [] args)
	{
		// Expression => any constant value or result is called expression 20    10+10  A   Ram
		// Condition => any statement which is returning boolean result is called condition ...  10 < 20
		
//		value == expression
//		switch(expression)
//		{
//		     case value : code
//		     break;
//		     
//		     case value : code
//		     break;
//		     
//		     case value : code
//		     break;
//		     
//		     default : code
//		}
		
//		switch(22) {
//		
//		case 1 : System.out.println("Aditya");
//		break;
//		
//		case 2 : System.out.println("Aryan");
//		break;
//		
//		case 3 : System.out.println("Chinmay");
//		break;
//		
//		default : System.out.println("Spoofer");
//		}
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Day : ");
		int day = sc.nextInt();
		
		switch(day) {
		
		case 1 : System.out.println("Monday...");
		break;
		
		case 2 : System.out.println("Tuesday...");
		break;
		
		case 3 : System.out.println("Wednesday...");
		break;
		
		case 4 : System.out.println("Thursday...");
		break;
		
		case 5 : System.out.println("Friday...");
		break;
		
		case 6 : System.out.println("Saturday...");
		break;
		
		case 7 : System.out.println("Sunday...");
		break;
		
		default : System.out.println("Invalid Day");
		}
		
	}
}
