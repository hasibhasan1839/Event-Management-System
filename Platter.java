
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Platter extends JFrame implements ActionListener  {
    
                JPanel p;
                JLabel logol,c1l,c2l,c3l,c4l,c5l,c6l,c7l,c8l;
                ImageIcon img,carticon,conicon,accoicon,c1icon,c2icon,c3icon,c4icon,c5icon,c6icon,c7icon,c8icon;
	
		JButton homeb,packageb,galleryb,aboutb,cartb,contactb,logoutb;
                
public Platter() {                
                     super(" Platter");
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
                contactb =new JButton( conicon);
                contactb.setBounds(930,43,48,50);
                contactb.setBackground(null);
                contactb.setBorder(null);
                p.add(contactb);
                
                
               logoutb = new JButton("Log out");
	        logoutb.setFont(new Font("Gill Sans MT",Font.BOLD,27));
		logoutb.setForeground(Color.white);
                logoutb.setBackground(new Color(255,0,0));
		logoutb.setBounds(1020,50,120,35);
                logoutb.setBorder(null);
		logoutb.addActionListener(this);
                logoutb.setBorder(null);
		p.add(logoutb);
                
                
                
                
                
                //Platter
                
               c1icon=new ImageIcon(getClass().getResource("image/Food/Morog Polao.jpg"));
               c1l =new JLabel( c1icon);
               c1l.setBounds(20,120,270,217);
               c1l.setBackground(null);
               c1l.setBorder(null);
               p.add(c1l);
               
                c1l= new  JLabel("Morog Polao");
		c1l.setFont(new Font("Gill Sans MT (",Font.PLAIN,20));
		c1l.setForeground(Color.white);
		c1l.setBounds(20,340,350,20);
		p.add(c1l);
                
                c2icon=new ImageIcon(getClass().getResource("image/Food/Beef Biryani.jpg"));
                c2l =new JLabel( c2icon);
                c2l.setBounds(310,120,270,217);
                c2l.setBackground(null);
                c2l.setBorder(null);
                p.add(c2l);
                
                c2l= new  JLabel(" Name :Beef Biryani");
		c2l.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		c2l.setForeground(Color.white);
		c2l.setBounds(310,340,350,20);
		p.add(c2l);
                
                c3icon=new ImageIcon(getClass().getResource("image/Food/Kacchi Biryani.jpg"));
                c3l =new JLabel( c3icon);
                c3l.setBounds(610,120,270,217);
                c3l.setBackground(null);
                c3l.setBorder(null);
                p.add(c3l);
                
                c3l= new  JLabel(" Name :Kacchi Biryani");
		c3l.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		c3l.setForeground(Color.white);
		c3l.setBounds(610,340,350,20);
		p.add(c3l);
                
                c4icon=new ImageIcon(getClass().getResource("image/Food/Choumen.jpg"));
                c4l =new JLabel( c4icon);
                c4l.setBounds(900,120,270,217);
                c4l.setBackground(null);
                c4l.setBorder(null);
                p.add(c4l);
                
                c4l= new  JLabel(" Name :Kacchi Biryani");
		c4l.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		c4l.setForeground(Color.white);
		c4l.setBounds(900,340,350,20);
		p.add(c4l);
                
                c5icon=new ImageIcon(getClass().getResource("image/Food/pani.jpg"));
                c5l =new JLabel( c5icon);
                c5l.setBounds(20,400,270,217);
                c5l.setBackground(null);
                c5l.setBorder(null);
                p.add(c5l);
                
                c5l= new  JLabel(" Name: pani puri ");
		c5l.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		c5l.setForeground(Color.white);
		c5l.setBounds(20,620,350,20);
		p.add(c5l);
                
                c6icon=new ImageIcon(getClass().getResource("image/Food/Chole Bhature.jpg"));
                c6l =new JLabel( c6icon);
                c6l.setBounds(310,400,270,217);
                c6l.setBackground(null);
                c6l.setBorder(null);
                p.add(c6l);
                
                c6l= new  JLabel(" Name :Chole Bhature");
		c6l.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		c6l.setForeground(Color.white);
		c6l.setBounds(310,620,350,20);
		p.add(c6l);
                
                c7icon=new ImageIcon(getClass().getResource("image/Food/Hyderabadi Biryani.jpg"));
                c8l =new JLabel( c8icon);
                c7l =new JLabel( c7icon);
                c7l.setBounds(610,400,270,217);
                c7l.setBackground(null);
                c7l.setBorder(null);
                p.add(c7l);
                
                c7l= new  JLabel(" Name: Hyderabadi Biryani");
		c7l.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		c7l.setForeground(Color.white);
		c7l.setBounds(610,620,350,20);
		p.add(c7l);
                
                c7icon=new ImageIcon(getClass().getResource("image/Food/Chola1.jpg"));
                c8l =new JLabel( c8icon);
                c7l =new JLabel( c7icon);
                c7l.setBounds(900,400,270,217);
                c7l.setBackground(null);
                c7l.setBorder(null);
                p.add(c7l);
                
                 c8l= new  JLabel(" Name: Chola ");
		 c8l.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		 c8l.setForeground(Color.white);
		 c8l.setBounds(900,620,350,20);
		p.add( c8l);
                
                
                
                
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
             else if(ae.getSource()== logoutb){
            Login l = new Login();
            this.setVisible(false);
            l.setVisible(true);
            }
             


        }
}

