
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener  {
    
                JPanel p;
                JLabel logol;
                ImageIcon img,carticon,conicon,cardicon,foodicon,weedicon,birthdayicon;
		
		JButton homeb,packageb,galleryb,aboutb,contactbb,contactb,logoutb,cardb,cardb1,foodb,foodb1,weddingb,weddingb1,birthdayb,birthdayb1;
                
public Home() {                
                     super(" Home");
                this.setBounds(170,30,1200,720);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);
                img =new ImageIcon(getClass().getResource("image/logo1.png"));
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
                
                cardb1 = new JButton("Event Card");
		cardb1.setFont(new Font("Gill Sans MT",Font.BOLD,23));
		cardb1.setForeground(Color.white);
                cardb1.setBackground(null);
		cardb1.setBounds(250,370,125,25);
                cardb1.setBorder(null);
		cardb1.addActionListener(this);
                cardb1.setBorder(null);
		p.add(cardb1);
                
                cardicon =new ImageIcon(getClass().getResource("image/Picture1.jpg"));
                cardb=new JButton( cardicon);
                cardb.setBounds(170,120,375,238);
                cardb.setBackground(null);
                cardb.setBorder(null);
                cardb.addActionListener(this);
                p.add(cardb);
                
                foodb = new JButton("FoodPlatter");
		foodb.setFont(new Font("Gill Sans MT",Font.BOLD,23));
		foodb.setForeground(Color.white);
                foodb.setBackground(null);
		foodb.setBounds(250,650,133,25);
		foodb.addActionListener(this);
                foodb.setBorder(null);
		p.add(foodb);
                
                foodicon =new ImageIcon(getClass().getResource("picture2.jpg"));
                foodb1=new JButton(foodicon );
                foodb1.setBounds(170,400,375,238);
                foodb1.setBackground(null);
                foodb1.setBorder(null);
                foodb1.addActionListener(this);
                p.add(foodb1);
                
                weddingb1= new JButton("Wedding");
		weddingb1.setFont(new Font("Gill Sans MT",Font.BOLD,23));
		weddingb1.setForeground(Color.white);
                weddingb1.setBackground(null);
		weddingb1.setBounds(780,370,100,25);
                weddingb1.setBorder(null);
		weddingb1.addActionListener(this);
                weddingb1.setBorder(null);
		p.add(weddingb1);
                
                weedicon =new ImageIcon(getClass().getResource("image/Picture3.jpg"));
                weddingb =new JButton(weedicon );
                weddingb.setBounds(700,120,375,238);
                weddingb.setBackground(null);
                weddingb.setBorder(null);
                weddingb.addActionListener(this);
                p.add(weddingb);
                
                birthdayb1 = new JButton("BirthDay");
		birthdayb1.setFont(new Font("Gill Sans MT",Font.BOLD,25));
		birthdayb1.setForeground(Color.white);
                birthdayb1.setBackground(null);
		birthdayb1.setBounds(780,650,106,25);
                birthdayb1.setBorder(null);
		birthdayb1.addActionListener(this);
                birthdayb1.setBorder(null);
		p.add(birthdayb1);
                
                birthdayicon=new ImageIcon(getClass().getResource("image/Picture4.jpg"));
                birthdayb=new JButton(birthdayicon );
                birthdayb.setBounds(700,400,375,238);
                birthdayb.setBackground(null);
                birthdayb.setBorder(null);
                birthdayb.addActionListener(this);
                p.add(birthdayb);
                
                 
                
                this.add(p);
}

  
    

         @Override
        public void actionPerformed(ActionEvent ae ){     
            
            if(ae.getSource()==logol){
            Home h = new Home();
            this.setVisible(false);
            h.setVisible(true);
            }
            else if(ae.getSource()== homeb){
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
             
            else if(ae.getSource()== cardb){
            Card c = new Card();
            this.setVisible(false);
            c.setVisible(true);
            }
            else if(ae.getSource()== cardb1){
            Card c1 = new Card();
            this.setVisible(false);
            c1.setVisible(true);
            }
            else if(ae.getSource()== foodb1){
            Platter p = new Platter();
            this.setVisible(false);
            p.setVisible(true);
            }
             else if(ae.getSource()== foodb){
            Platter p = new Platter();
            this.setVisible(false);
            p.setVisible(true);
            }
             else if(ae.getSource()== birthdayb ){
            Gallery5 g5 = new Gallery5();
            this.setVisible(false);
            g5.setVisible(true);
            }
            
             else if(ae.getSource()== birthdayb1){
             Gallery5 g5 = new Gallery5();
            this.setVisible(false);
            g5.setVisible(true);
            }
             else if(ae.getSource()==  weddingb){
            Gallery6 g6 = new Gallery6();
            this.setVisible(false);
            g6.setVisible(true);
            }
            
             else if(ae.getSource()==  weddingb1){
             Gallery6 g6 = new Gallery6();
            this.setVisible(false);
            g6.setVisible(true);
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
