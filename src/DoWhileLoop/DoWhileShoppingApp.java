package DoWhileLoop;

import java.util.Scanner;

public class DoWhileShoppingApp
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		double price = 0;
		String name = "";
		
		do
		{
			System.out.println("\n**********Welcome To Our Shopping App**********");
			System.out.println("1. Vivo(15K)");
			System.out.println("2. Iphone(120K)");
			System.out.println("3. Samsung(40K)");
			System.out.println("4. Reno(65K)");
			System.out.println("5. Exit");
			
			System.out.print("\nEnter choice of mobile want to purchase : "+"\n");
			int choice = sc.nextInt();
			
			if(choice == 1)
			{
				System.out.println("You have selected vivo...");
				name = "Vivo";
				price = 15000;
				System.out.println("Your purchase is sucessfully completed...");
			}
			else if(choice == 2)
			{
				System.out.println("You have selected Iphone...");
				name = "Iphone";
				price = 120000;
				System.out.println("Your purchase is sucessfully completed...");
			}
			else if(choice == 3)
			{
				System.out.println("You have selected Samsung...");
				name = "Samsung";
				price = 40000;
				System.out.println("Your purchase is sucessfully completed...");
			}
			else if(choice == 4)
			{
				System.out.println("You have selected Reno...");
				name = "Reno";
				price = 65000;
				System.out.println("Your purchase is sucessfully completed...");
			}
			else if(choice == 5)
			{
				System.out.println("Thank you");
				break;
			}
			else
			{
				System.out.println("\nInvalid Choice "+choice+".....");
			}
		}
		while(true);
		
		System.out.println("\n===============Reciept===============");
		System.out.println("Mobile Name : "+name);
		System.out.println("Price : "+price);
	}

}
