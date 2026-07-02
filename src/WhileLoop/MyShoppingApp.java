package WhileLoop;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Scanner;

public class MyShoppingApp
{

	public static void main(String[] args)
	{
		double grandTotalBill = 0;
		
		int mobileTotalQty = 0;
		int headsetTotalQty = 0;
		int shirtTotalQty = 0;
		int bagTotalQty = 0;
		
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
			System.out.println("1. Mobile");
			System.out.println("2. Headset");
			System.out.println("3. Shirt");
			System.out.println("4. Bagpack");
			System.out.println("5. Print Bill");
			
			System.out.print("\nEnter your choice from 1 - 5 : ");
			int choice = sc.nextInt();
			
			if(choice == 1)
			{
				System.out.println("\nMobile Category.....");
				System.out.println("\nIphone 17 Pro Max 1TB");
				System.out.println("Price MRP. ₹1,89,900");
				
				System.out.print("\nEnter the qty : ");
				int qty = sc.nextInt();
				
				
				if(qty > 0)
				{
					double phonePrice  = 189000.00;
					double grandTotalphone = qty * phonePrice;
					
					grandTotalBill += grandTotalphone;
					mobileTotalQty += qty;
					
					System.out.print("Grand Total : \u20B9"+grandTotalBill+"\n\nThank you for your purchase\n===========================");
					System.out.println("\n");
				}
				else
				{
					System.out.println("\nPlease enter correct quantity.....\n");
				}
			}
			else if(choice == 2)
			{
				System.out.println("\nHeadset Category.....");
				System.out.println("\nAirpodes Pro 2nd Generation");
				System.out.println("Price MRP. ₹22,499");
				
				System.out.print("\nEnter the qty : ");
				int qty = sc.nextInt();
				
				
				if(qty > 0)
				{
					double headsetPrice  = 22499.00;
					double grandTotalHeadset = qty * headsetPrice;
					
					grandTotalBill += grandTotalHeadset;
					
					headsetTotalQty += qty;
					
					System.out.print("Grand Total : \u20B9"+grandTotalBill+"\n\nThank you for your purchase\n===========================");
					System.out.println("\n");
				}
				else
				{
					System.out.println("\nPlease enter correct quantity.....\n");
				}				
			}
			else if(choice == 3)
			{
				System.out.println("\nShirts Category.....");
				System.out.println("\nMen Embroided SuperDry Shirt M-Size");
				System.out.println("Price MRP. ₹7,499");
				
				System.out.print("\nEnter the qty : ");
				int qty = sc.nextInt();
				
				
				if(qty > 0)
				{
					double shirtPrice  = 7499.00;
					double grandTotalShirt = qty * shirtPrice;
					
					grandTotalBill += grandTotalShirt;
					shirtTotalQty += qty;
					
					System.out.print("Grand Total : \u20B9"+grandTotalBill+"\n\nThank you for your purchase\n===========================");
					System.out.println("\n");

				}
				else
				{
					System.out.println("\nPlease enter correct quantity.....\n");
				}				
			}
			else if(choice == 4)
			{
				System.out.println("\nBags Category.....");
				System.out.println("\nNike Men Backpack Black(21L)");
				System.out.println("Price MRP. ₹2,295");
				
				System.out.print("\nEnter the qty : ");
				int qty = sc.nextInt();
				
				
				if(qty > 0)
				{
					double bagPrice  = 2295.00;
				    double grandTotalBag = qty * bagPrice;
				    
				    grandTotalBill += grandTotalBag;
					bagTotalQty += qty;
					
					System.out.print("Grand Total : \u20B9"+grandTotalBill+"\n\nThank you for your purchase\n===========================");
					System.out.println("\n");
				}
				else
				{
					System.out.println("\nPlease enter correct quantity.....\n");
				}				
			}
			else if(choice == 5)
			{
				double discount = 0;
				double discountPercentage = 0;
				
				if(grandTotalBill >= 200000)
				{
					discountPercentage = 15;   // 15% Discount
				}
				else if(grandTotalBill >= 25000)
				{
					discountPercentage = 10;   // 10% Discount
				}
				else if(grandTotalBill >= 10000)
				{
					discountPercentage = 5;    // 10% Discount
				}
				else if(grandTotalBill >= 10000)
				{
					discountPercentage = 2;    // 2% Discount
				}
				else
				{
					discountPercentage = 0;    // 0% Discount
				}
				
				discount = grandTotalBill * discountPercentage / 100.0;
				double finalTotalBill = grandTotalBill - discount;
				
				
				System.out.println("\n======================================================================\n");
				System.out.printf("%43s%n", "MyShoppingApp\n");
				System.out.println("--------------------------------RECEIPT-------------------------------\n");
				
				Random rand = new Random();
				int billNumber = rand.nextInt(900000) + 100000; 
				
				LocalDateTime now = LocalDateTime.now();
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
				String dateTime = now.format(formatter);
				
				System.out.printf("%70s%n", "Bill No. : " + billNumber);
				System.out.printf("%70s%n", dateTime);
				
				System.out.println("----------------------------------------------------------------------");				
				System.out.printf("%-30s %-15s %-10s %-15s%n", "Item", "Price", "Qty", "Total");
				System.out.println("----------------------------------------------------------------------\n");
				
				if(mobileTotalQty > 0)
				{
				    System.out.printf("%-30s \u20B9%-14.2f %-10d \u20B9%-15.2f%n",
				            "iPhone 17 Pro Max",
				            189900.00,
				            mobileTotalQty,
				            mobileTotalQty * 189900.00);
				}

				if(headsetTotalQty > 0)
				{
				    System.out.printf("%-30s \u20B9%-14.2f %-10d \u20B9%-15.2f%n",
				            "AirPods Pro 2nd Gen",
				            22499.00,
				            headsetTotalQty,
				            headsetTotalQty * 22499.00);
				}

				if(shirtTotalQty > 0)
				{
				    System.out.printf("%-30s \u20B9%-14.2f %-10d \u20B9%-15.2f%n",
				            "SuperDry Shirt M-Size",
				            7499.00,
				            shirtTotalQty,
				            shirtTotalQty * 7499.00);
				}

				if(bagTotalQty > 0)
				{
				    System.out.printf("%-30s \u20B9%-14.2f %-10d \u20B9%-15.2f%n",
				            "Nike Backpack 21L",
				            2295.00,
				            bagTotalQty,
				            bagTotalQty * 2295.00);
				}

				System.out.println("----------------------------------------------------------------------\n");

				System.out.printf("%-57s \u20B9%.2f%n", "Grand Total: ", grandTotalBill);
				
				if(discountPercentage >=2)
				System.out.printf("%-57s \u20B9%.2f%n", "Discount (" + discountPercentage + "%):", discount);
				
				System.out.printf("%-57s \u20B9%.2f%n", "Final Amount:", finalTotalBill);

				System.out.println("======================================================================");
				System.out.printf("%50s%n", "Thank You For Shopping With Us!");
				System.out.println("======================================================================");
				
				break;
			}
			else
			{
				System.out.println("\nKindly enter right choice\n");
			}
		}
		
		
		
	}

}
