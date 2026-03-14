import java.util.*;
class B
{
	static Scanner sc=new Scanner(System.in);
    	static int n=sc.nextInt();
    	public static void main(String [] args)
	{
            int a=0,b=1;
            while(a<n)
            {
		if((b-a)>1)
		{
			for(int i=a+1;i<b;i++)
			{
				if(i<=n)
				System.out.print(i+" ");
			}
		}
		int c=a+b;
                a=b;
                b=c;
            }
	}
}