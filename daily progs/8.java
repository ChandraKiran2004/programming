//8.Write a program to print all numbers which are divisible by 11 from 250 to 550.
class H
{
	public static void main(String [] args)
	{
		for(int i=250;i<=550;i++)
		{
			if(i%11==0)
			{
				System.out.println(i);
			}
		}
	}
}
/*
C:\Users\chand\OneDrive\Attachments\Desktop\programming>javac 8.java

C:\Users\chand\OneDrive\Attachments\Desktop\programming>java H
253
264
275
286
297
308
319
330
341
352
363
374
385
396
407
418
429
440
451
462
473
484
495
506
517
528
539
550*/