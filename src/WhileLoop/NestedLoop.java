package WhileLoop;

public class NestedLoop {

	public static void main(String[] args)
	{
		int i = 1;
		
		while(i <= 5)
		{
	
			int j = 1;
			
			while(j <= 5)
			{
				System.out.println("Ram");
				j++;
			}
			
			if(i == 3)
			break;
			System.out.println("Lakhan");
			i++;
		}
	}

}
