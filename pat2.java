import java.io.*;

class pxr
{
	int r=0;
	int rl=0;
	int cl=0;
	int c=0;
	char ch='A';

	public void accept()
	{
		try
		{
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

			System.out.print("\n Enter rowsline:");
			rl=Integer.parseInt(br.readLine());

			//System.out.print("\n Enter colline:");
			//cl=Integer.parseInt(br.readLine());
		}
		catch(Exception e)
		{
			System.out.print(e);
		}
	}
	public void display()
	{


		for (r=rl;r>=1;r--)
		{
			for(c=1;c<=r;c++)
			{
				System.out.print(ch);
				ch++;

			}

			System.out.println();
		}
	}
}
class pat2
{
	public static void main(String args[])
	{
		pxr p=new pxr();
		p.accept();
		p.display();

	}

}