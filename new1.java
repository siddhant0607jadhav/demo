import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class new1 implements ActionEvent
{
	public static void main(Strig args[])
	{
  f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
 
 
 JButton b =new JButton("Click");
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
 public void actionPerformed(ActionEvent ae)
{
  
   l2.setText("click button");
}


}
}
