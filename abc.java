import javax.swing.*;
import java.awt.*;
class abc
{
  abc()
  {
    Frame f =new Frame("login");
    f.setLayout(null);
    
 //  f.setDefaultCloseOperation(Frame.EXIT_ON_CLOSE);
    
   
    MenuBar mb = new MenuBar();
    f.setMenuBar(mb);
    Menu m = new Menu("File");
    mb.add(m);
    Menu m1 = new Menu("       Edit");
    mb.add(m1);
    MenuItem  i1 = new MenuItem("New");
    MenuItem  i2 = new MenuItem("New Window");
    MenuItem  i3 = new MenuItem("open");
    MenuItem  i4 = new MenuItem("Save");
    MenuItem  i5 = new MenuItem("Save as");
    m.add(i1);
    m.add(i2);
    m.add(i3);
m.add(i4);
m.add(i5);
 
   JProgressBar jp = new JProgressBar();
   //jp.setStringPainted(true);
   //jp.setValue(100);


   f.add(jp);

   
 

 
    f.setBackground(Color.red);
    f.setVisible(true);
   }
public static void main(String args[])
{
 abc a = new abc();
}
}