import java.io.*;

class one
{
	int r1,r2,ans;
	public void accept(int f1, int f2)
	{
		r1=f1;
		r2=f2;
		ans=2*(r1*r2)/(r1+r2);

		System.out.println("\n HM="+ans);


	}
}
class two
{
	public static void main(String args[])
	{
		try
		{
			int a,b;

			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

			System.out.println("\n Enter First Num:");
			a=Integer.parseInt(br.readLine());

			System.out.print("\n Enter second Num:");
			b=Integer.parseInt(br.readLine());

			one o=new one();
			o.accept(a,b);

		}
		catch(Exception e)
		{
			System.out.print(e);
		}


	}
}