package DoWhileLoop;

import java.util.Scanner;

public class DoWhileLoopBank
{

	public static void main(String[] args)
	{
		double bankBalance = 4000;
		int choice = 0;
		int attempts = 3;
		
		Scanner sc = new Scanner(System.in);
		
		     do
		     {
		
		    	 System.out.print("Enter Your Pin : ");
		    	 int pin = sc.nextInt();
		    	 
					
					if(pin == 2131)
					{
						do
						{
							System.out.println("\n1. Deposit");
							System.out.println("2. Withdraw");
							System.out.println("3. Check Balance");
							System.out.println("4. Exit");
							
							System.out.print("\nEnter your choice 1  -  4 : ");
							choice = sc.nextInt();
							
							if(choice == 1)
							{
								System.out.print("\nEnter amount to deposit : ");
								int amount = sc.nextInt();
								
								if(amount > 0)
								{
									bankBalance += amount;
									System.out.println(bankBalance+" amount deposited successfully....\n");
								}
								else
								{
									System.out.println("\nEnter correct amount...");
								}
							}
							else if(choice == 2)
							{
								System.out.print("\nEnter amount to withdraw : ");
								int withdrawalAmount = sc.nextInt();
								
								if(withdrawalAmount <= bankBalance)
								{
									bankBalance -= withdrawalAmount;
									System.out.println(withdrawalAmount+" amount withdrawl sucessfully...\nYour Current Account Balance : "+bankBalance+"\n");
								}
								else
								{
									System.out.println("Insufficient Balance\n");
								}
							}
							else if(choice == 3)
							{
								System.out.print("\nDear Customer Your Current Bank Balance : "+bankBalance+"\n\n");
							}
							else if(choice == 4)
							{
								System.out.println("Thank You! For Visiting At SBI BANK...");
							}
				
							
						}while(choice != 4);
						break;
		            }
					else
					{
						attempts--;
						System.out.println("Incorrect Pin... You have "+attempts+" left...");
						
						if(attempts == 0)
						{
							System.out.println("Account Blocked... Due to multiple incorrect pin...");
							break;
						}
					}
					
					
		  }while(true);
	}

}
