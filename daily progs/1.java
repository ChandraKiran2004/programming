//1.Write a program to convert kg to g. (Input 56kg print in grams)
import java.util.Scanner;
class A
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of Kg's:");
		int kg=sc.nextInt();
		System.out.println(kg+"kg="+1000*kg+"grams");
	}
}
/*C:\Users\chand\OneDrive\Attachments\Desktop\programming>javac 1.java

C:\Users\chand\OneDrive\Attachments\Desktop\programming>java A
Enter no of Kg's:
5
5kg=5000grams*/
