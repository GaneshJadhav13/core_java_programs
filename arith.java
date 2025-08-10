class pqr
{

	public void add()
	{
		int a=10;
		int b=20;

		System.out.print("\n Addition of Number="+(a+b));

	}
	public void sub()
	{
		int a=10;
		int b=20;

		System.out.println("\n Subtraction of number="+(a-b));
	}
	public void multi()
	{
		int a=10;
		int b=20;

		System.out.print("\n Multiplication="+(a*b));

	}
	public void div()
	{
		int a=10;
		int b=20;

		System.out.print("\n Dividion="+(a/b));
	}

}

class arith
{
	public static void main(String args[])
	{
		pqr x=new pqr();
		x.add();
		x.sub();
		x.multi();
		x.div();

	}

}