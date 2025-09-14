
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NameG16 extends JFrame implements ActionListener  {
 
                JPanel p;
                ImageIcon img1 ;
		JButton homeb,packageb,galleryb,aboutb,cartb,contactb,logoutb,nextb,learnb,g1,g2,g3,g4,g5,g6,g7,g8;
                
               
    
    
 public NameG16(){
    
     
      super(" G8 ");
                this.setBounds(170,30,1200,720);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);
                
                p = new JPanel();
		p.setSize(new Dimension(1200,720));
		p.setBackground(new Color(51,63,80));
		p.setLayout(null);                
                
                img1 =new ImageIcon(getClass().getResource("image/G Folder/G16.jpg"));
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
            Gallery6 h1= new Gallery6();
            this.setVisible(false);
            h1.setVisible(true);
            }
    
    
    
    
    
}
}
