public class demo3 
{
	int a=0;
	public void run(int a)	
	{
	a=this.a;			
	System.out.println("Hello world ! ="+a);
	}	
	public static void main (String args[])
	{
		demo3 obj= new demo3();
		obj.run(20);
	}
}