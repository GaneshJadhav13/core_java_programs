import java.io.*;

class pqr
{

	int r=0;
	int rl=0;
	int c,cl=0;

	public void accept()
	{
		try
		{
			BufferedReader br= new BufferedReader(new InputStreamReader(System.in));




			System.out.println("\n Enter row line:");
			rl=Integer.parseInt(br.readLine());

			System.out.print("\n Enter col Line:");
			cl=Integer.parseInt(br.readLine());



		}
		catch(Exception e)
		{
			System.out.print(e);
		}

	}
	public void display()
	{
		for (r=1;r<=rl;r++)
		{
			for(c=1;c<=cl;c++)
			{
				System.out.print('*');
			}
			System.out.println();
		}
	}
}
class pat1
{
	public static void main(String args[])
	{
		pqr p=new pqr();
		p.accept();
		p.display();

	}
}