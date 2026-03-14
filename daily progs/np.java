import java.util.*;
class A
{
	static Scanner sc=new Scanner(System.in);
	static int n=sc.nextInt();
	static int bP=0;
	static int aP=0;
	public static void main(String [] args)
	{
		bP(n);
		aP(n);
		int b=n-bP;
		int a=aP-n;
		if(b<a)
		{
			System.out.print("nearest prime:"+bP);
		}
		else if(a<b)
		{
			System.out.print("nearest prime"+aP);
		}
		else
		{
			System.out.print("nearest primes are:"+bP+" "+aP);
		}		 	
	}
	static boolean isPrime(int n)
	{
		int fc=0;
 		for(int i=2;i<=(int)Math.sqrt(n);i++)
		{
			if(n%i==0)
			{
				fc++;
				break;
			}
		}
		if(fc==0&&n>1)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	static int bP(int n)
	{
		for(int i=n-1;i>=2;i--)
		{
			if(isPrime(i))
			{
				bP=i;
				return bP;
			}
		}
		return -1;
	}
	static int aP(int n)
	{
		for(int i=n+1; ;i++)
		{
			if(isPrime(i))
			{
				aP=i;
				return aP;
			}
		}
	}

}