

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Package extends JFrame implements ActionListener  {
    
                JPanel p,p1,p2,p3;
                JLabel logol,g1,l1,l2,l3,l4;
                ImageIcon img,conicon;
		JButton homeb,packageb,galleryb,aboutb,contactb,logoutb,contactbb;
                
public Package() {                
                     super(" Package");
                this.setBounds(170,30,1200,720);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);
                
                p = new JPanel();
		//p.setSize(new Dimension(1279,720));
                p.setBounds(0,0,1200,130);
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
                
                
                
                //VIP 
                p1 = new JPanel();
		//p1.setSize(new Dimension(400,700));
                p1.setBounds(0,0,420,700);
		p1.setBackground(new Color(86,68,46));
		p1.setLayout(null);
                
                l1 =new JLabel("VIP Package ");
                l1.setFont(new Font("Gill Sans MT",Font.BOLD,30));
                l1.setBounds(70,5,450,400);
                l1.setForeground(new Color(255,192,0));
                l1.setBackground(new Color(96,96,0));
                p1.add(l1);
                
                  l1 =new JLabel("* Bar Service");
                l1.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l1.setBounds(70,70,450,400);
                l1.setForeground(Color.white);
                l1.setBackground(null);
                p1.add(l1);
                
                  l1 =new JLabel("* Champagne & Cider Toast ");
                l1.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l1.setBounds(70,110,450,400);
                l1.setForeground(Color.white);
                l1.setBackground(Color.black);
                p1.add(l1);
                
                  l1 =new JLabel("* Invitations & Accessories ");
                l1.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l1.setBounds(70,150,450,400);
                l1.setForeground(Color.white);
                l1.setBackground(Color.black);
                p1.add(l1);
                
                  l1 =new JLabel("* Dj & MC Services ");
                l1.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l1.setBounds(70,190,450,400);
                l1.setForeground(Color.white);
                l1.setBackground(Color.black);
                p1.add(l1);
                
                l1 =new JLabel("* Chairs & Linens");
                l1.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l1.setBounds(70,230,450,400);
                l1.setForeground(Color.white);
                l1.setBackground(Color.black);
                p1.add(l1);
                
                l1 =new JLabel("* Centerpieces");
                l1.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l1.setBounds(70,270,450,400);
                l1.setForeground(Color.white);
                l1.setBackground(Color.black);
                p1.add(l1);
                
                l1 =new JLabel("* Photobooth");
                l1.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l1.setBounds(70,310,450,400);
                l1.setForeground(Color.white);
                l1.setBackground(Color.black);
                p1.add(l1);
                
                l1 =new JLabel("Price : 52,000 TAKA ");
                l1.setFont(new Font("Gill Sans MT",Font.BOLD,27));
                l1.setBounds(70,350,450,400);
                l1.setForeground(Color.white);
                l1.setBackground(Color.black);
                p1.add(l1);
                
                //Normal
                p2= new JPanel();
		//p2.setSize(new Dimension(400,590));
                p2.setBounds(420,5,420,700);
		p2.setBackground(new Color(131,162,98));
		p2.setLayout(null);
                
                l2 =new JLabel("Normal Package ");
                l2.setFont(new Font("Gill Sans MT",Font.BOLD,30));
                l2.setBounds(100,5,450,400);
                l2.setForeground(new Color(86,68,48));
                //l2.setBackground(new Color(96,96,0));
                p2.add(l2);
                
                l2 =new JLabel("* Photographer");
                l2.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l2.setBounds(100,70,450,400);
                l2.setForeground(Color.white);
                //l2.setBackground(Color.black);
                p2.add(l2);
                
                l2 =new JLabel("* Reception Decor");
                l2.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l2.setBounds(100,110,450,400);
                l2.setForeground(Color.white);
                //l2.setBackground(Color.black);
                p2.add(l2);
                
                l2 =new JLabel("* Dj & MC Services ");
                l2.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l2.setBounds(100,150,450,400);
                l2.setForeground(Color.white);
               //l2.setBackground(Color.black);
                p2.add(l2);
                
                l2 =new JLabel("* Centerpieces ");
                l2.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l2.setBounds(100,190,450,400);
                l2.setForeground(Color.white);
               // l2.setBackground(Color.black);
                p2.add(l2);
                
                l2 =new JLabel("Price : 39,000 TAKA ");
                l2.setFont(new Font("Gill Sans MT",Font.BOLD,27));
                l2.setBounds(100,230,450,400);
                l2.setForeground(Color.white);
                //l2.setBackground(Color.black);
                p2.add(l2);
                
               
                
                //Basic
                p3 = new JPanel();
		
                p3.setBounds(900,0,500,200);
		p3.setBackground(new Color(135,85,47));
		p3.setLayout(null);
                
                l3 =new JLabel("Basic Package");
                l3.setFont(new Font("Gill Sans MT",Font.BOLD,30));
                l3.setBounds(900,5,450,400);
                l3.setForeground(new Color(131,162,98));
                //l3.setBackground(new Color(96,96,0));
                p3.add(l3);
                
                l3 =new JLabel("* Dj & MC Services");
                l3.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l3.setBounds(900,70,450,400);
                l3.setForeground(Color.white);
                l3.setBackground(Color.black);
                p3.add(l3);
                
                l3 =new JLabel("* Wedding  Cake ");
                l3.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l3.setBounds(900,110,450,400);
                l3.setForeground(Color.white);
                l3.setBackground(Color.black);
                p3.add(l3);
                
                l3 =new JLabel("* Reception Decor");
                l3.setFont(new Font("Gill Sans MT",Font.BOLD,25));
                l3.setBounds(900,150,450,400);
                l3.setForeground(Color.white);
                l3.setBackground(Color.black);
                p3.add(l3);
                
                l3 =new JLabel("Price : 24,000 TAKA");
                l3.setFont(new Font("Gill Sans MT",Font.BOLD,27));
                l3.setBounds(900,190,450,400);
                l3.setForeground(Color.white);
                l3.setBackground(Color.black);
                p3.add(l3);
                
                
                this.add(p);
                this.add(p1);
                this.add(p2);
                this.add(p3);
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
