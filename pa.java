import java.awt.*;
import java.awt.event.*;

class pa extends Frame //implements ActionListener
{
	Label l = new Label("hii");
	Button b = new Button("click");
	
	pa()
	{
        this.add(l);
		l.setBounds(250,330,100,50);
		
		this.add(b);
		b.setBounds(250,250,100,30);
		
		
		this.setLayout(null);
		this.setVisible(true);
	}
	
	

	public static void main(String args[])
	{
		pa p = new pa(); 
	}
}