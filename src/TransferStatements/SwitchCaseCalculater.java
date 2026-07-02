package TransferStatements;

import java.util.Scanner;

public class SwitchCaseCalculater {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter num1 : ");
		int a = sc.nextInt();
		
		System.out.print("Enter num2 : ");
		int b = sc.nextInt();
		
		System.out.print("Enter operator : ");
		char operator = sc.next().charAt(0);
		
	    int result = switch(operator)
					 {
						case '+' -> a + b;
						case '-' -> a - b;
						case '*' -> a * b;
						case '/' -> a / b;
						default -> 0;
					 };
					 
		System.out.println("Result : "+result);
	}

}
