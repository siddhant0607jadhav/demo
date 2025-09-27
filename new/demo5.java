class demo1 extends Thread
{
	public void run()	
	{
		System.out.println("Hello world !"+this.getPriority());
		try
		{
			Thread.sleep(29999500);
		}catch(InterruptedException e){}
		System.out.println("ok!");
	}	
}
public class demo5 
{
	public static void main(String args[])throws InterruptedException
	{
		demo1 obj=new demo1();
		obj.start();
		System.out.println("is it alive? "+obj.isAlive());
		obj.join();
		System.out.println("is it alive? "+obj.isAlive());
		System.out.println("Main thread resumes after t1 completes.");	
	}
}