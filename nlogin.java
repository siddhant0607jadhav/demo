
import java.awt.*;
import java.awt.event.*;
 public class nlogin implements ActionListener
{
  public static void main(String args[])
{
 Frame f =new Frame("jLOGIN");
 
 Label l =new Label("UserName");
 l.setBounds(200,150,80,30);
 
 TextField t =new TextField();
 t.setBounds(300,150,200,30);
 
 Label l1 =new Label("Password");
 l1.setBounds(200,280,80,30);
 
 TextField t1 =new TextField();
 t1.setBounds(300,280,200,30);
 
  Label l2 =new Label();
 l2.setBounds(330,400,80,30);
 
//f.setDefaultCloseOperation(Frame.EXIT_ON_CLOSE);
 
 Button b =new Button("Click");
 b.setBounds(330,360,120,30);
 b.setBackground(Color.yellow);
 f.add(l);
 f.add(t); 
 f.add(l1);
 f.add(t1);
 f.add(b);
 f.add(l2);
 f.setLayout(null);
 f.setVisible(true);
 
 b.addActionListener(this);
}
 public void actionPerformed(ActionEvent e)
{
  
   l2.setText("click button");
}
}
