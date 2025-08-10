import java.io.*;

class xyz
{
	int sn=0;
	int en=0;
	int i=0;
	int ch=0;


	public void accept()
	{
		try
		{

			System.out.print("\n\n*--------------MENU--------------*");

			System.out.print("\n 1. Start TO End");
			System.out.print("\n 2. Even Numbers");
			System.out.print("\n 3. Odd Numbers");
			System.out.print("\n 4. Positive Numbers");
			System.out.print("\n 5. Negative Numbers");
			System.out.print("\n 6. Reverse ");
			System.out.print("\n 7. Show All it Once\n\n");


			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

			System.out.print("\n Enter Start No:");
			sn=Integer.parseInt(br.readLine());

			System.out.print("\n Enter End No:");
			en=Integer.parseInt(br.readLine());

			System.out.print("\n Enter Your Choice:");
			ch=Integer.parseInt(br.readLine());




		}
		catch(Exception e)
		{
			System.out.print(e);
		}

	}
	public void display()
	{
		while(true)
		{
		accept();

		if(ch==1)
		{
			start();
		}
		else if(ch==2)
		{
			even();

		}
		else if(ch==3)
		{
			odd();

		}
		else if(ch==4)
		{
			positive();
		}
		else if(ch==5)
		{
			negative();
		}
		else if(ch==6)
		{
			reverse();
		}
		else if(ch==7)
		{
			all();
		}

		if(ch==8)
		{
			break;
		}
	}
	}

	public void start()
	{
		for(i=sn;i<=en;i++)
		{
			System.out.print("\n\t\t "+i);
		}

	}
	public void even()
	{
		for(i=sn;i<=en;i++)
		{
			if(i%2==0)
			{
			System.out.print("\n\t\t "+i);
			}
		}


	}
	public void odd()
	{
		for(i=sn;i<=en;i++)
		{
			if(i%2!=0)
			{
			System.out.print("\n\t\t "+i);
			}
		}

	}
	public void positive()
	{
		for(i=sn;i<=en;i++)
		{
			if(i>0)
			{
			System.out.print("\n\t\t "+i);
			}
		}


	}
	public void negative()
	{
		for(i=sn;i<=en;i++)
			{
				if(i<0)
				{
				System.out.print("\n\t\t "+i);
				}
			}

	}
	public void reverse()
	{
		for(i=en;i>=sn;i--)
			{

				System.out.print("\n\t\t "+i);

			}

	}
	public void all()
	{
		System.out.print("\n Start to end :");
		for(i=sn;i<=en;i++)
		{
			System.out.print("\n\n\t"+i);
		}

		System.out.print("\n EVEN :");
		for(i=sn;i<=en;i++)
		{
			if(i%2==0)
			{
			System.out.print("\n\n\t"+i);
			}
		}

		System.out.print("\n ODD :");
		for(i=sn;i<=en;i++)
		{
			if(i%2!=0)
			{
			System.out.print("\n\n\t"+i);
			}
		}

		System.out.print("\n POSITIVE: :");
		for(i=sn;i<=en;i++)
		{
			if(i>0)
			{
			System.out.print("\n\n\t"+i);
			}
		}

		System.out.print("\n NEGATIVE :");
		for(i=sn;i<=en;i++)
		{
			if(i<0)
			{
			System.out.print("\n\n\t"+i);
			}
		}

		System.out.print("\n REVERSE :");
		for(i=en;i>=sn;i--)
		{
			System.out.print("\n\n\t"+i);

		}

	}

}
class loop1
{
	public static void main(String args[])
	{
		xyz x=new xyz();
		x.display();

	}

}