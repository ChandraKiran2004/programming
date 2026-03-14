//2Write a program to covert temperature from degree C to F. (Input 80C)
import java.util.Scanner;
class B
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter temperature in degree Celsius:");
		double c=sc.nextInt();
		double f=(c*9/5)+32;
		System.out.println(c+"degree celsius="+f+"fahrenheit");	
		
	}
}
/*
C:\Users\chand\OneDrive\Attachments\Desktop\programming>javac 2.java

C:\Users\chand\OneDrive\Attachments\Desktop\programming>java B
Enter temperature in degree Celsius:
98
98.0degree celsius=208.4fahrenheit

C:\Users\chand\OneDrive\Attachments\Desktop\programming>*/