import javax.swing.*;
import java.awt.*;
//import java.awt.event.*;
class s
{
 s()
 {
 JFrame f =new JFrame("jLOGIN");
 
 JLabel l =new JLabel("UserName");
 l.setBounds(200,150,80,30);
 
 JTextField t =new JTextField();
 t.setBounds(300,150,200,30);
 
 JLabel l1 =new JLabel("Password");
 l1.setBounds(200,280,80,30);
 
 JPasswordField t1 =new JPasswordField();
 t1.setBounds(300,280,200,30);
 
  JLabel l2 =new JLabel();
 l2.setBounds(330,400,80,30);
 
 f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
 JButton b =new JButton("Click");
 b.setBounds(330,360,120,30);
 b.setBackground(Color.yellow);
 f.add(l);
 f.add(t); 
 f.add(l1);
 f.add(t1);
 f.add(b);
 f.add(l2);


 JProgressBar jp = new JProgressBar(0,200);
 jp.setBounds(330,450,200,30);
 jp.setString("Siddhant");
 jp.setStringPainted(true);
 jp.setValue(40);
 f.add(jp);
  
 f.setLayout(null);
 f.setVisible(true);




}
 public static void main(String args[])
{
  s a = new s();
}
}