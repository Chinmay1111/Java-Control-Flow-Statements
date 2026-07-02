package TransferStatements;

public class SwitchCaseWhenJava14 {

	public static void main(String[] args)
	{
		// New way to write switch case syntax
		// After java 14
		// No break is needed
		// More easy
		
//		switch(expression)
//		{
//			case value1 -> code;
//			case value2 -> code;
//			case value3 -> code;
//			.
//			.
//			case valuen -> code;
//		}
		
//		int day = 1;
		
//		switch(day)
//		{
//			case 1 -> System.out.println("Monday");
//			case 2 -> System.out.println("Tuesday");
//			case 3 -> System.out.println("Wednesday");
//			case 4 -> System.out.println("Thrusday");
//			case 5 -> System.out.println("Friday");
//			case 6 -> System.out.println("Saturday");
//			case 7 -> System.out.println("Sunday");
//			default -> System.out.println("Invalid Day...");
//		}
		
		int day = 1;
		
		switch(day)
		{
			case 6,7 -> System.out.println("Weekend...");
			
			default -> System.out.println("Weekdays...");
		}
		
	}

}
