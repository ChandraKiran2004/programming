import java.util.*;
class A
{
    static Scanner sc=new Scanner(System.in);
    static int n=sc.nextInt();
    public static void main(String [] args){
        for(int i=0;i<=n;i++)
        {
            int a=0,b=1;
            while(a<i)
            {
                int c=a+b;
                a=b;
                b=c;
            }
            if(a!=i)
            {
            System.out.println(i+" ");
            }
        }
    }
}