package TransferStatements;

public class SwitchCaseAfterJava14StoreInString {

	public static void main(String[] args)
	{
		int day;
		
		
		
		String result = switch(day = 1)
						{
							case 1 -> "Monday";
							case 2 -> "Tuesday";
							case 3 -> "Wednesday";
							case 4 -> "Thrusday";
							case 5 -> "Friday";
							case 6 -> "Saturday";
							case 7 -> "Sunday";
							default -> "Invalid Day";
						};
						
		System.out.println(result);
	}

}
