import java.io.*;

class one
{
	int a=0;
	int b=0;
	int ch=0;
	int ans=0;
	public void choice()
	{
		accept();

		try
		{


			if(ch==1)
			{
				cal1();
			}
			else if(ch==2)
			{
				cal2();
			}
			else
			{
				System.out.print("\n Invalid ch !\n");
			}
		}
		catch (Exception e)
		{
			System.out.print(e);
		}
	}

	public void accept()
	{
		try
		{
				BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

				System.out.print("\n Enter F:");
				a=Integer.parseInt(br.readLine());

				System.out.print("\n Enter F:");
				b=Integer.parseInt(br.readLine());

				System.out.print("\n Enter ch:");
				ch=Integer.parseInt(br.readLine());
		}
		catch(Exception e)
		{
			System.out.print("\n Error:"+e);
		}

	}
	public void cal1()
	{
		ans=a+b;
		System.out.print("\n addition="+ans);
	}
	public void cal2()
	{
		ans=a-b;
		System.out.print("\n Subtraction="+ans);
	}

}
class choice1

{
	public static void main(String args[])
	{
			one o=new one();
			o.choice();
	}
}