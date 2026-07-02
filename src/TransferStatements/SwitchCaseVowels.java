package TransferStatements;

import java.util.Scanner;

public class SwitchCaseVowels {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Aplhabet : ");
		char vowels = sc.next().charAt(0);
		
		 String result = switch(vowels)
				{
				case 'a', 'e', 'i', 'o', 'u' , 'A', 'E', 'I', 'O', 'U' -> "Vowel";
				default -> "Consonants";
				};
		
		System.out.println(result);
	}

}
