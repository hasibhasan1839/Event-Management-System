
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Contact extends JFrame implements ActionListener {
    
                JPanel p;
                JLabel logol,l1,l2,g1;
                ImageIcon img,conicon;
	        JButton homeb,packageb,galleryb,aboutb,contactbb,contactb,logoutb;
                ImageIcon img1;
		
public Contact() {                
                   super(" Card");
                this.setBounds(170,30,1200,735);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);
                
                p = new JPanel();
		p.setSize(new Dimension(1200,720));
		p.setBackground(new Color(51,63,80));
		p.setLayout(null);
                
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
                
                
                img1 =new ImageIcon(getClass().getResource("image/C.jpg"));
                g1= new  JLabel(img1);
		g1.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g1.setBounds(0,90,1200,700);
		p.add(g1);
                
                
                 
               /*l1= new JLabel("SHAIDUL ISLAM RAFI");
		l1.setFont(new Font("Algerian",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(450,130,600,35);
		p.add(l1);
                
                 l1= new JLabel("Mobile : 01828388980");
		l1.setFont(new Font("Algerian",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(440,170,600,35);
		p.add(l1);
                
                 l1= new JLabel("WhatsApp : 01828388980");
		l1.setFont(new Font("Algerian",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(430,210,600,35);
		p.add(l1);
                
                 l1= new JLabel("Telegram  :01913019201");
		l1.setFont(new Font("Algerian",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(440,250,600,35);
		p.add(l1);
                
                 l1= new JLabel("Email :  ");
		l1.setFont(new Font("Algerian",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(410,290,600,35);
		p.add(l1);
                
                l1= new JLabel("rafishaidul@gmail.com ");
		l1.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(520,285,600,35);
		p.add(l1);
                
              
                
                l2= new JLabel("HASIBUL HASAN");
		l2.setFont(new Font("Algerian",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(480,350,600,35);
		p.add(l2);
                
                 l2= new JLabel("Mobile  : 01632020627");
		l2.setFont(new Font("Algerian",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(440,390,600,35);
		p.add(l2);
                
                 l2= new JLabel("WhatsApp : 01791215056");
		l2.setFont(new Font("Algerian",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(430,430,600,35);
		p.add(l2);
                
                 l2= new JLabel("Telegram : 01632020627");
		l2.setFont(new Font("Algerian",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(440,470,600,35);
		p.add(l2);
                
                 l2= new JLabel(" Email :");
		l2.setFont(new Font("Algerian",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(400,510,600,35);
		p.add(l2);
                
                l1= new JLabel("hhasibul544@gmail.com ");
		l1.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(515,506,600,35);
		p.add(l1);
                
                 l2= new JLabel("Thank You For Visit us");
		l2.setFont(new Font("Algerian",Font.BOLD,40));
		l2.setForeground(new Color(0,176,240));
		l2.setBounds(350,590,600,35);
		p.add(l2); 
                
               */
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
             
                else if(ae.getSource()==logoutb ){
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
