import java.awt.*;
import java.awt.event.*;

public class mouse extends Frame implements MouseListener
{
	Label l = new Label();
	
	mouse()
	{
		this.setVisible(true);
		this.add(l);
		l.setBounds(200,200,100,30);
		l.setBackground(Color.red);
		this.setLayout(null);
		l.addMouseListener(this);
		
		
	}
	
	public void mouseClicked(MouseEvent m)
	{
		l.setText("mouseClicked");
	}
	public void mouseEntered(MouseEvent m)
	{
		l.setText("mouseEnterd");
	}
	public void mouseExited(MouseEvent m)
	{
		l.setText("mouseExited");
		
	}
	public void mousePressed(MouseEvent m)
	{
		l.setText("mousePressed");
		
	}
  public void mouseReleased(MouseEvent m)
  {
	  l.setText("mouseReleased");
  }
  
  public static void main(String ar[])
  {
	  mouse o = new mouse();
  }
  
  
}

