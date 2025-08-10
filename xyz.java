class xyz
{
	public static void main(String args[])
	{
		int a,b;
		a=Integer.parseInt(args[0]);
		b=Integer.parseInt(args[1]);

		findam(a,b);
	}
	public static void findam(int a, int b)
	{
		int ans=(a+b)/2;

		System.out.print("\n A.M="+ans+"\n");
	}
}