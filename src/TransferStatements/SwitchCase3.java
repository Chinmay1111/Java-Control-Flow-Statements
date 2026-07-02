package TransferStatements;

import java.util.Scanner;

public class SwitchCase3 {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the name : ");
		String name = sc.next();
		
		switch(name)
		{
			case "Ram" : System.out.println("Welcome "+name.toUpperCase());
			break;
			
			case "Laxman" : System.out.println("Welcome "+name.toUpperCase());
			break;
			
			default : System.out.println("Invalid Name "+name);
		}
	}

}
