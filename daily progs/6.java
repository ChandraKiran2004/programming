//6.Write a program to perform simple math based on the user inputs by using Switch condition.(+ , - , * , /)
import java.util.Scanner;
class F
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		System.out.println("Enter value of a:");
		int a=sc.nextInt();
		System.out.println("Enter value of b:");
		int b=sc.nextInt();
		switch(n)
		{
			case 1:System.out.println("Addition: "+(a+b));
			case 2:System.out.println("Subtraction: "+(a-b));
			case 3:System.out.println("Multiplication: "+(a*b));
			case 4:System.out.println("Division: "+(a/b));
		}
	}
}
/*C:\Users\chand\OneDrive\Attachments\Desktop\programming>javac 6.java

C:\Users\chand\OneDrive\Attachments\Desktop\programming>java F
Enter a number:
1
Enter value of a:
10
Enter value of b:
5
Addition: 15
Subtraction: 5
Multiplication: 50
Division: 2*/