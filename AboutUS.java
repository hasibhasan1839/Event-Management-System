
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AboutUS extends JFrame implements ActionListener {
    
                JPanel p;
                JLabel logol,l1,l2,rafi1,hasib3;
                ImageIcon img,conicon,img1,img2;
	        JButton homeb,packageb,galleryb,aboutb,contactb,logoutb,contactbb;
		
public AboutUS() {                
                   super(" Card");
                this.setBounds(170,30,1200,720);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);
                
                p = new JPanel();
		p.setSize(new Dimension(1200,720));
		p.setBackground(new Color(51,63,80));
		p.setLayout(null);
                
              img1 =new ImageIcon(getClass().getResource("image/rafi2.png"));
                rafi1 =new JLabel(img1);
                rafi1.setBounds(90,120,180,180);
                rafi1.setBackground(null);
                rafi1.setBorder(null);
                p.add(rafi1);


                img2 =new ImageIcon(getClass().getResource("image/hasib3.png"));
                hasib3 =new JLabel(img2);
                hasib3.setBounds(650,120,180,180);
                hasib3.setBackground(null);
                hasib3.setBorder(null);
                p.add(hasib3);
			 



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
                
                l1= new JLabel("SHAIDUL ISLAM RAFI");
		l1.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(50,310,600,35);
		p.add(l1);
                
                 l1= new JLabel("ID:22-48215-2");
		l1.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(50,350,600,35);
		p.add(l1);
                
                 l1= new JLabel("Department of  CSE");
		l1.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(50,400,600,35);
		p.add(l1);
                
                 l1= new JLabel("American International University");
		l1.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(50,450,600,35);
		p.add(l1);
                
                 l1= new JLabel(" Of Bangladesh");
		l1.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(50,500,600,35);
		p.add(l1);
                
                l1= new JLabel(" Contribute to ");
		l1.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(150,550,600,35);
		p.add(l1);
                
                 l1= new JLabel(" GUI,FILE,ACTION LISTENER");
		l1.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l1.setForeground(Color.WHITE);
		l1.setBounds(60,600,600,35);
		p.add(l1);
                
               
                
                l2= new JLabel("HASIBUL HASAN");
		l2.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(620,310,600,35);
		p.add(l2);
                
                 l2= new JLabel("ID:22-48026-2");
		l2.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(620,350,600,35);
		p.add(l2);
                
                 l2= new JLabel("Department of  CSE");
		l2.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(620,400,600,35);
		p.add(l2);
                
                 l2= new JLabel("American International University");
		l2.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(620,450,600,35);
		p.add(l2);
                
                 l2= new JLabel(" Of Bangladesh");
		l2.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(620,500,600,35);
		p.add(l2);
                
                l2= new JLabel(" Contribute to ");
		l2.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(680,550,600,35);
		p.add(l2);
                
                l2= new JLabel(" GUI");
		l2.setFont(new Font("Walbaum Display (Headings)",Font.BOLD,27));
		l2.setForeground(Color.WHITE);
		l2.setBounds(750,600,600,35);
		p.add(l2); 
                
               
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