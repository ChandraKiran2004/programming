//3.Declare and initialize 3 three variable and print the biggest number.
class C
{
	public static void main(String [] args)
	{
		int a=10,b=20,c=15;
		if(a>b&&a>c)
		{
			System.out.println("a is biggest number");
		}
		else if(b>a&&c>a)
		{
			System.out.println("b is biggest number");
		}
		else
		{
			System.out.println("c is biggest number");
		}
		
	}
}
/*
C:\Users\chand\OneDrive\Attachments\Desktop\programming>javac 3.java

C:\Users\chand\OneDrive\Attachments\Desktop\programming>java C
b is biggest number*/