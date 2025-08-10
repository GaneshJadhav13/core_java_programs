class cal
{
	int r1,r2;
	int ans=0;

	public void result(int f1,int f2)
	{
		r1=f1;
		r2=f2;

		ans=r1*r2;

		System.out.println("\n Multiplication="+ans);
	}
}
class accept2
{
	public static void main(String arr[])
	{
		int a,b=0;

		a=Integer.parseInt(arr[0]);
		b=Integer.parseInt(arr[1]);

		cal c=new cal();

		c.result(a,b);

	}


}