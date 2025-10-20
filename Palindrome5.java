import java.util.Scanner;
	public class Palindrome5
	{
		public static void main(String[]args)
		{
			Scanner sc = new Scanner(System.in);
			int number,num=0,reverse=0;
			
			System.out.println("Enter a 3-digit number");
			number=sc.nextInt();
			num=number;
			
			if(num>100 && num<999)
			{
				while(num>0)
				{
				reverse=(reverse*10)+(num%10);
				num=num/10;
				}
				System.out.println("The reverse number is "+ " "+ reverse);
				
				if(reverse==number)
				{
					System.out.println("The number is a palindrome");
				}else
				{
					System.out.println("The number is not a palindrome");

				}
			}else
			{
				System.out.println("The number is not 3 digit long");
			}
		}
	}