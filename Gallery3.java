
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gallery3 extends JFrame implements ActionListener  {
    
                JPanel p;
                JLabel logol,g1,l1;
                ImageIcon img,conicon,img1;
	
		JButton homeb,packageb,galleryb,aboutb,contactbb,contactb,logoutb,nextb,backb;
                
public Gallery3() {                
                     super(" Gallery3");
                this.setBounds(170,30,1200,720);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);
                
                p = new JPanel();
		p.setSize(new Dimension(1200,720));
		p.setBackground(new Color(51,63,80));
		p.setLayout(null);
                
                //logo image
                img =new ImageIcon(getClass().getResource("image/logo1.png"));
                logol =new JLabel(img);
                logol.setBounds(0,0,150,140);
                logol.setBackground(Color.black);
                logol.setBorder(null);
                p.add(logol);
                
                
                homeb = new JButton("Home");
		homeb.setFont(new Font("Gill Sans MT",Font.BOLD,27));
		homeb.setForeground(Color.white);
                homeb.setBackground(null);
		homeb.setBounds(179,50,80,25);
                homeb.setBorder(null);
		homeb.addActionListener(this);
                homeb.setBorder(null);
		p.add(homeb);
                
                packageb = new JButton("Package");
		packageb.setFont(new Font("Gill Sans MT",Font.BOLD,27));
		packageb.setForeground(Color.white);
                packageb.setBackground(null);
	        packageb.setBounds(320,50,105,31);
                packageb.setBorder(null);
		packageb.addActionListener(this);
                packageb.setBorder(null);
		p.add(packageb);
                
                galleryb= new JButton("Gallery");
		galleryb.setFont(new Font("Gill Sans MT",Font.BOLD,27));
		galleryb.setForeground(Color.white);
                galleryb.setBackground(null);
		galleryb.setBounds(480,50,92,30);
                galleryb.setBorder(null);
		galleryb.addActionListener(this);
                galleryb.setBorder(null);
		p.add(galleryb);
                
                aboutb = new JButton("About Us");
		aboutb.setFont(new Font("Gill Sans MT",Font.BOLD,27));
		aboutb.setForeground(Color.white);
                aboutb.setBackground(null);
		aboutb.setBounds(630,50,124,30);
                aboutb.setBorder(null);
		aboutb.addActionListener(this);
                aboutb.setBorder(null);
		p.add(aboutb);
                
               
                
                contactb = new JButton("Contact");
		contactb.setFont(new Font("Gill Sans MT",Font.BOLD,27));
		contactb.setForeground(Color.white);
                contactb.setBackground(null);
		contactb.setBounds(815,50,103,30);
                contactb.setBorder(null);
		contactb.addActionListener(this);
                contactb.setBorder(null);
		p.add(contactb);
                
                conicon =new ImageIcon(getClass().getResource("image/contact.png"));
                contactbb =new JButton( conicon);
                contactbb.setBounds(930,43,48,50);
                contactbb.setBackground(null);
                contactbb.setBorder(null);
                contactbb.addActionListener(this);
                p.add(contactbb);
                
                
               logoutb = new JButton("Log out");
	        logoutb.setFont(new Font("Gill Sans MT",Font.BOLD,27));
		logoutb.setForeground(Color.white);
                logoutb.setBackground(new Color(255,0,0));
		logoutb.setBounds(1020,50,120,35);
                logoutb.setBorder(null);
		logoutb.addActionListener(this);
                logoutb.setBorder(null);
		p.add(logoutb);
                
                l1= new JLabel("Display  4");
		l1.setFont(new Font("Algerian",Font.PLAIN,30));
		l1.setForeground(Color.white);
                //l1.setBackground(new Color(255,204,255));
		l1.setBounds(490,120,190,30);
		p.add(l1);
                
               img1 =new ImageIcon(getClass().getResource("gallary/g4.jpg"));
                g1= new  JLabel(img1);
		g1.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g1.setBounds(-45,115,1200,600);
		p.add(g1);
                
                nextb= new JButton("Next");
		nextb.setFont(new Font("Serif",Font.BOLD,15));
		nextb.setForeground(Color.white);
                nextb.setBackground(new Color(91,239,193));
		nextb.setBounds(1105,650,80,25);
                nextb.setBorder(null);
		nextb.addActionListener(this);
		p.add(nextb);
                
                 backb= new JButton("Back");
		 backb.setFont(new Font("Serif",Font.BOLD,15));
		 backb.setForeground(Color.white);
                 backb.setBackground(new Color(91,239,193));
		 backb.setBounds(1105,600,80,25);
                 backb.setBorder(null);
		 backb.addActionListener(this);
		p.add( backb);
                
                this.add(p);
}

         @Override
        public void actionPerformed(ActionEvent ae ){     
            
            
            if(ae.getSource()== homeb){
            Home h1= new Home();
            this.setVisible(false);
            h1.setVisible(true);
            }
             else if(ae.getSource()== galleryb){
            Gallery g = new Gallery();
            this.setVisible(false);
            g.setVisible(true);
            }
            
             else if(ae.getSource()== nextb){
            Gallery4 g4 = new Gallery4();
            this.setVisible(false);
            g4.setVisible(true);
            }
            else if(ae.getSource()== backb){
            Gallery2 g1 = new Gallery2();
            this.setVisible(false);
            g1.setVisible(true);
            }
             else if(ae.getSource()==packageb ){
            Package p = new Package();
            this.setVisible(false);
            p.setVisible(true);
            }
              else if(ae.getSource()== logoutb){
            Login l = new Login();
            this.setVisible(false);
            l.setVisible(true);
            }
            else if(ae.getSource()== aboutb ){
            AboutUS a = new AboutUS();
            this.setVisible(false);
            a.setVisible(true);
            }            
             else if(ae.getSource()== contactb ){
            Contact c = new Contact();
            this.setVisible(false);
            c.setVisible(true);
            }
             else if(ae.getSource()== contactbb ){
            Contact c = new Contact();
            this.setVisible(false);
            c.setVisible(true);
            }
            


        }
}
