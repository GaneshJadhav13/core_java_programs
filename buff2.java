import java.io.*;
class one
{
	int a=0;
	int b=0;
	int ans=0;

		public void accept()
		{
            try
            {


            BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

			System.out.println("\n Enter fisrt Num:");
			a=Integer.parseInt(br.readLine());

			System.out.println("\n Enter second Num:");
			b=Integer.parseInt(br.readLine());

		    }
            catch(EXception e)
            {
                System.out.print(e);
            }
        }

		public void cal()
		{
			ans=a+b;

		}

		public void display()
		{
			System.out.println("\n Addition ="+ans);
		}



}
class buff2
{
	public static void main(String args[])
	{
		one o=new one();
		o.accept();
		o.cal();
		o.display();

	}
}