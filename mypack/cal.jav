package mypack;
import java.util.*;
public class cal
{
  public void show();
  {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter 1 number");
  int i=sc.nextInt();
  System.out.println("Enter 2 number");
  int j=sc.nextInt();
  System.out.println("---------------------");
  System.out.println("Add=" +(i+j));
  System.out.println("sub=" +(i-j));
  System.out.println("mul=" +(i*j));
  System.out.println("div=" +(i/j));
}
}