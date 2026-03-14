/*5.Declare & initialize a number. Check whether the number is in range 0-100 or not. If not in range print invalid input. Else – if the number is in range 90-100 then print Super Smart, 80-90 print Smart,70-80 print smart enough, 60-70 print just smart, 35-60 print no smart, 0-35 print dump.*/
import java.util.Scanner;
class E
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		if(a>=0&&a<=100)
		{
			if(a>90&&a<=100)
			{
				System.out.println("super smart");
			}
			else if(a>90&&a<=100)
			{
				System.out.println("super smart");
			}
			else if(a>80&&a<=90)
			{
				System.out.println("smart");
			}
			else if(a>70&&a<=80)
			{
				System.out.println("smart enough");
			}
			else if(a>60&&a<=70)
			{
				System.out.println("just smart");
			}
			else if(a>35&&a<=60)
			{
				System.out.println("no smart");
			}
			else
			{
				System.out.println("dump");
			}
		}
		else
		{
			System.out.println("invalid input");
		}	
	}
}
/*C:\Users\chand\OneDrive\Attachments\Desktop\programming>javac 5.java

C:\Users\chand\OneDrive\Attachments\Desktop\programming>java E
Enter a number:
80
smart enough*/