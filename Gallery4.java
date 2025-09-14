
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gallery4 extends JFrame implements ActionListener  {
    
                JPanel p;
                JLabel logol,g1,l1,l2,l3,l4;
                ImageIcon img,conicon,img1;
	
		JButton homeb,packageb,galleryb,aboutb,contactbb,contactb,logoutb,learnb,backb;
                
public Gallery4() {                
                    super(" Gallery 4");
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
                
                img1 =new ImageIcon(getClass().getResource("gallary/g5.jpg"));
                g1= new  JLabel(img1);
		g1.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g1.setBounds(100,250,500,250);
		p.add(g1);
                
                
                
                learnb= new JButton("Learn More");
		learnb.setFont(new Font("Serif",Font.BOLD,20));
		learnb.setForeground(new Color(255,192,0));
                learnb.setBackground(new Color(217,217,217));
		learnb.setBounds(900,450,150,25);
                learnb.setBorder(null);
		learnb.addActionListener(this);
		p.add(learnb);
                
                 l1 =new JLabel("Our extensive selection of luxury services and ");
                l1.setFont(new Font("Montserrat",Font.BOLD,20));
                l1.setBounds(710,150,450,400);
                l1.setForeground(Color.white);
                l1.setBackground(null);
                p.add(l1);
                
                
                
                l2 =new JLabel("exacting personalized service let you plan your ");
                l2.setFont(new Font("Montserrat",Font.BOLD,20));
                l2.setBounds(710,170,500,400);
                l2.setForeground(Color.white);
                l2.setBackground(null);
                p.add(l2);
                
                l3 =new JLabel("special day with ease. ");
                l3.setFont(new Font("Montserrat",Font.BOLD,20));
                l3.setBounds(710,190,400,400);
                l3.setForeground(Color.white);
                l3.setBackground(null);
                p.add(l3);
                
                l4 =new JLabel("Wedding Planning");
                l4.setFont(new Font("Serif",Font.BOLD,40));
                l4.setBounds(750,80,400,400);
                l4.setForeground(Color.white);
                l4.setBackground(null);
                p.add(l4);
                
                backb= new JButton("Back");
		 backb.setFont(new Font("Serif",Font.BOLD,15));
		 backb.setForeground(Color.white);
                 backb.setBackground(new Color(91,239,193));
		 backb.setBounds(1000,650,80,25);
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
             else if(ae.getSource()==packageb ){
            Package p = new Package();
            this.setVisible(false);
            p.setVisible(true);
            }
             else if(ae.getSource()==learnb ){
            Package p = new Package();
            this.setVisible(false);
            p.setVisible(true);
            }
            else if(ae.getSource()==backb ){
            Gallery3 g3 = new Gallery3 ();
            this.setVisible(false);
            g3.setVisible(true);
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
