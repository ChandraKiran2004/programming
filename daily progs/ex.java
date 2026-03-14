import java.util.Scanner;
class A
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a value:");
		int a=sc.nextInt();
		System.out.print("Enter b value:");
		int b=sc.nextInt();
		int c=0,sum=0,count=0;
		for(int i=a;i<=b;i++)//11-20
		{
			if(i%2==0)
			{//12,14,16,18,20
				c++;//c=1,2,3,4,5
				if(c%2==1)
				{//12,16,20
					sum+=i;//0+12=12,12+16=28,28+20=48
					if(c==1)
					{
						System.out.print(i);//12
					}
					else
					{
						System.out.print("+"+i);//+16+20=
					}
					count++;	
				}
			}
		}
		int avg=sum/count;
		System.out.println("="+sum);
		System.out.print("avg="+avg);
	}
}
//12+16+20=48
//sop(hii)hii

