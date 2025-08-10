import java.io.*;
import java.lang.*;

class swap
{
		int  r1,r2,t=0;

		public void display1(int f1,int f2)
		{
			try
			{
				r1=f1;
				r2=f2;

				System.out.print("\n Numbers before swap A="+r1+" and B= "+r2+"\n");
				t=r1;
				r1=r2;
				r2=t;

				System.out.println("\n Number aftr swap A="+r1+"and B="+r2+"\n");

			}
			catch (Exception e)
				{
					System.out.print("\n What happened="+e);
				}

		}

}
class accept3
{
			int a,b;

			public static void main(String arr[])
			{
				int a,b;
				try{

					a=Integer.parseInt(arr[0]);
					b=Integer.parseInt(arr[1]);

					swap x=new swap();
					x.display1(a,b);
				}
				catch(Exception e)
				{
					System.out.println("\n ERROR BY ="+e);
				}

			}

}