
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NameG2 extends JFrame implements ActionListener  {
 
                JPanel p;
                ImageIcon img1;
		JButton g1;
               
    
    
 public NameG2(){
    
     
      super(" G2");
                this.setBounds(170,30,1200,720);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);
                
                p = new JPanel();
		p.setSize(new Dimension(1200,720));
		p.setBackground(new Color(51,63,80));
		p.setLayout(null);                
                
                img1 =new ImageIcon(getClass().getResource("image/G Folder/G2.jpg"));
                g1= new  JButton(img1);
		g1.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g1.setBounds(0,0,1200,720);
                  g1.addActionListener(this);
		p.add(g1);
     
              this.add(p);
     
     
     
 }  
                @Override     
                public void actionPerformed(ActionEvent ae ){     
 
    if(ae.getSource()==g1){
            Gallery5 h1= new Gallery5();
            this.setVisible(false);
            h1.setVisible(true);
            }
    
    
    
    
    
}
}
