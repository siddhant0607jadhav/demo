interface demo
{	final int i=10;
	public void show();		
}
class demo1 implements demo
{
	public void show()
	{
		System.out.println("Hello world!");
	}
}
public class demo2
{
	public static void main(String args[])
{
		demo1 obj =new demo1();
		obj.show();
}
}