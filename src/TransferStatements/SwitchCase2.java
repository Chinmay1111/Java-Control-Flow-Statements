package TransferStatements;

import java.util.Scanner;

public class SwitchCase2
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Grade : ");
		char grade = sc.next().charAt(0);
		
		switch(grade) {
			
			case 'A' : System.out.println("Excellent");
			break;
			
			case 'B' : System.out.println("Very Good");
			break;
			
			case 'C' : System.out.println("Good");
			break;
			
			case 'D' : System.out.println("Poor");
			break;
			
			case 'E' : System.out.println("Satisfactory");
			break;
			
			default: System.out.println("Fail");
			break;
			
		}
	}
}
