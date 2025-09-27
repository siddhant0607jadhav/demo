public class demo1 extends Thread
{
	public void run()	
	{
		System.out.println("Hello world !"+this.getPriority());
	}	
	public static void main (String args[])
	{
		demo1 obj= new demo1();
		obj.setPriority(Thread.MAX_PRIORITY);
		obj.start();
	}
}
