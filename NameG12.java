
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NameG12 extends JFrame implements ActionListener  {
 
                JPanel p;
                JLabel logol,l1,l2,l3,l4;
                ImageIcon img,carticon,conicon,accoicon,img1,img2,img3,img4,img5,img6,img7,img8;
		JButton homeb,packageb,galleryb,aboutb,cartb,contactb,logoutb,nextb,learnb,g1,g2,g3,g4,g5,g6,g7,g8;
                JRadioButton birth,wedd ;
                ButtonGroup grp;
    
    
 public NameG12(){
    
     
      super(" G8 ");
                this.setBounds(170,30,1200,720);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);
                
                p = new JPanel();
		p.setSize(new Dimension(1200,720));
		p.setBackground(new Color(51,63,80));
		p.setLayout(null);                
                
                img1 =new ImageIcon(getClass().getResource("image/G Folder/G12.jpg"));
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
