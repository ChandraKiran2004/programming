import java.util.*;
class A
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		char ch=' ';
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			if(ch==' ')
			{
				ch='1';
				System.out.print("1");
			}
			else if(ch=='@')
			{
				ch='1';
				System.out.print(", 1");
			}
			else if(ch=='1')
			{
				ch='a';
				System.out.print(", a");
			}
			else
			{
				ch='@';
				System.out.print(", @");
			}
		}		
	}
}