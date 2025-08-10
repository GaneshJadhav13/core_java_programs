class iccs
{
    public void display1()
    {
        int a=90;
        int b=78;

        System.out.println("\n additipn="+(a+b));
    }
    public void display2()
    {
        int a=90;
        int b=78;

        System.out.println("\nSubtraction="+(a-b));
    }

}
class abc 
{
    public static void main(String[] args) 
    {
        iccs x=new iccs();
        x.display1();
        x.display2();
    }
}
