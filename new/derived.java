class base
{
	public void parent()
	{
	System.out.println("This is Parent");
	}
}
class intermediate extends base
{
	public void subparent()
	{
	System.out.println("This is intermediate");
	}
}
public class derived extends intermediate
{
	public static void main (String args[])
	{
	derived obj=new derived();
	obj.parent();
	obj.subparent();
	}
}
