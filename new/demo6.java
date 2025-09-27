class demo implements Runnable 
{
	public void run ()
	{
		System.out.println("ok!");
	}
}
public class demo6 
{
	public static void main (String args[])
	{
		Thread t1=new Thread(new demo());
		t1.start();
	}
}