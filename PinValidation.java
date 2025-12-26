// Lock duration doubles after each lock
// Example: 1s → 2s → 4s → 8s (exponential backoff)

import java.util.Scanner;
class PinValidation
{
	public static void main(String[] args) throws InterruptedException
	{
		Scanner sc = new Scanner(System.in);
		int storePin = 1234 ;
		int duration = 2000 ;

		outerLoop:
		for(;;)
		{
			int attempts = 3;
			do
			{
				System.out.print("\nEnter your pin : ");
				int userPin = sc.nextInt();

				if(userPin == storePin)
				{
					System.out.println("\nPHONE UNLOCKED\n");
					break outerLoop;
				}
				else
				{				
					System.out.println("\nINVALID PIN\n");
					//System.out.println("Attempts left : " + --attempts);   
					System.out.println("Attempts left : " + (attempts-1));
						 attempts--;
				}
				
			}while(attempts!=0);
			System.out.println("\nPhone disabled for " + (duration/1000) + " seconds\n");
			Thread.sleep(duration);
			duration *= 2;
		}
	}
}




// Lock duration increases based on the number of times the phone is locked
// 1st lock = 1 second, 2nd lock = 2 seconds, 3rd lock = 3 seconds, and so on


import java.util.Scanner;
class PinValidation 
{
	public static void main(String[] args)  throws InterruptedException
	{
		Scanner sc = new Scanner(System.in);
		int storePin = 1234;
		int lockCount =1;

		outerLoop:
		for(;;)
		{
			int attempts = 3;
			do
			{
				System.out.print("Enter your pin : ");
				int userPin = sc.nextInt();
			
				if(userPin == storePin)
				{
					System.out.println("PHONE UNLOCKED");
					break outerLoop;
				}
				else
				{
					System.out.println("INVALID PIN");
					System.out.println("Attempts left : " + --attempts);
				}
			}while(attempts != 0);
		
			int duration = lockCount * 1000;
			System.out.println("Phone disabled for " + lockCount + " seconds");
			Thread.sleep(duration);
			lockCount++;
		}
	}
}			















		