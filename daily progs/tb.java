import java.util.*;
class Tb
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		for(int i=r;i>=1;i--)
		{
			for(int j=1;j<=i;j++)
			{
				if(i==1||i==r||j==1||j==i)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
		
	}
}