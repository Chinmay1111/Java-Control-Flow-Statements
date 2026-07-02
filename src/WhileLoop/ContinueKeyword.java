package WhileLoop;

public class ContinueKeyword
{

	public static void main(String[] args)
	{
		// continue - continue keyword is used to skip the iterations
		
		for(int i = 1, k = 1; i <= 5; i++) // i = 1  j = 3 skip , i = 2  j = 3 skip, i = 3  j = 3 skip
		{
			for(int j = 1; j <= 5; j++)
			{
				if(j == 3 || j == 5)
				continue;
				
				System.out.println("Ram :"+k);
				k++;				
			}
		}
		
		
		
		
		
		
		
		
		
//		for(int i = 1, k = 1; i <= 3; i++) // i = 1  j = 3 skip , i = 2  j = 3 skip, i = 3  j = 3 skip
//		{
//			for(int j = 1; j <= 5; j++)
//			{
//				if(j == 3)
//				continue;
//				
//				System.out.println("Ram :"+k);
//				k++;				
//			}
//		}		
		
		
		
		
		
		
//		for(int i = 1; i <= 10; i++)
//		{
//			if(i == 3 || i == 5)
//			continue;
//			
//			System.out.println(i);
//		}	
		
		
			
		
		
//		for(int i = 1; i <= 5; i++)
//		{
//			if(i == 2)
//			continue;
//			System.out.println(i);
//		}
	}

}
