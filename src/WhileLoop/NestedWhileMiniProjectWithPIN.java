package WhileLoop;

import java.util.Scanner;

public class NestedWhileMiniProjectWithPIN
{

	public static void main(String[] args)
	{
		double bankBalance = 1500.00;
		Scanner sc = new Scanner(System.in);
		
		int attempts = 3;
		
		while(attempts > 0)
		{
			System.out.print("Enter PIN : ");
			int pin = sc.nextInt();
			
			if(pin == 2028)
			{
				while(true)
				{
					System.out.println("\n1. Deposit");
					System.out.println("2. Withdraw");
					System.out.println("3. Check Balance");
					System.out.println("4. Exit");
					
					System.out.print("\nEnter your choice...1 - 4 : ");
					int choice = sc.nextInt();
					
					if(choice == 1)
					{
						System.out.print("\nEnter Deposit Amount : ");
						int depositAmount = sc.nextInt();
						
						if(depositAmount > 0)
						{
							bankBalance +=depositAmount;
							System.out.println("\nAmount Deposited Successfully....\nYour current bankbalance is "+bankBalance);
						}
						else
						{
							System.out.println("Invalid Amount");
						}
						
					}
					else if(choice == 2)
					{
						System.out.print("Enter amount to withdraw : ");
						int withdrawAmount = sc.nextInt();
						
						if(withdrawAmount <= bankBalance)
						{
							bankBalance -=withdrawAmount;
							System.out.println("\nAmount Withdrawn Successfully....\nYour current bankbalance is "+bankBalance);
						}
						else
						{
							System.out.println("Insufficient Bank Balance");
						}
					}
					else if(choice == 3)
					{
						System.out.println("\nYour current bank balance : "+bankBalance);
					}
					else if(choice == 4)
					{
						System.out.println("Thank You For Using AXIS BANK ATM....\nDo Visit Again");
						break;
					}

				}
				
				break;
			}
			else
			{
				attempts--;
				System.out.println("Incorrect PIN\nYou have "+attempts+" attempt(s) left...");
				
				if(attempts == 0)
				{
					System.out.println("Dear Customer, your bank account is temporarily blocked...\nDue to multiple wrong attempts");
				}
			}
		}
	}

}

