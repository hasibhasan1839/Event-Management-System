
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gallery5 extends JFrame implements ActionListener {
    
                JPanel p;
                JLabel logol,l1,l2;
                ImageIcon img,conicon,img1,img2,img3,img4,img5,img6,img7,img8;
		JButton homeb,packageb,galleryb,aboutb,contactbb,contactb,logoutb,g1,g2,g3,g4,g5,g6,g7,g8,g9,g10,g11,g12,g13,g14,g15,g16;
                JRadioButton birth,wedd ;
                ButtonGroup grp;
                
public Gallery5() {                
                      super(" BirthDay");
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

                 l1= new JLabel("Please click any picture to see full picture ");
		l1.setFont(new Font("Arial Narrow",Font.PLAIN,30));
		l1.setForeground(new Color (255,255,0));
                //l1.setBackground(new Color(255,204,255));
		l1.setBounds(400,120,690,40);
		p.add(l1);
                
                l2= new JLabel("What do you want to see ");
		l2.setFont(new Font("Gill Sans MT (Body)",Font.PLAIN,25));
		l2.setForeground(Color.white);
                //l1.setBackground(new Color(255,204,255));
		l2.setBounds(50,125,690,40);
		p.add(l2);
           
                grp =new ButtonGroup();
                
               
                
                birth = new JRadioButton("BirthDay");
                birth.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		birth.setBounds(50,165,120,30);
                birth.setForeground(Color.white);
                birth.setBackground(null);
                birth.setBorder(null);
                birth.addActionListener(this);
		p.add(birth);
                
                
                wedd = new JRadioButton("Wedding");
                wedd.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		wedd.setBounds(170,165,150,30);
                wedd.setForeground(Color.white);
                wedd.setBackground(null);
                wedd.setBorder(null);
                wedd.addActionListener(this);
		p.add(wedd);
                
                grp.add(birth);
                grp.add(wedd);
                
		  //Gallery8
		

                img1 =new ImageIcon(getClass().getResource("image/g2.jpg"));
                g1= new  JButton(img1);
		g1.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g1.setBounds(330,210,220,170);
                g1.addActionListener(this);
		p.add(g1);
                
                
                g2= new  JButton(" Name :G1");
		g2.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		g2.setForeground(Color.white);
		g2.setBackground(null);
		g2.setBounds(70,400,150,20);
		g2.setBorder(null);
                g2.addActionListener(this);
		p.add(g2);
                
                
                img2 =new ImageIcon(getClass().getResource("image/g1.png"));
                g3= new  JButton(img2);
		g3.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g3.setBounds(50,210,220,170);
                g3.addActionListener(this);
		p.add(g3);
                
                g4= new  JButton(" Name :G2");
		g4.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		g4.setForeground(Color.white);
		g4.setBackground(null);
		g4.setBounds(350,400,150,20);
		g4.setBorder(null);
                g4.addActionListener(this);
		p.add(g4);

     	        img3 =new ImageIcon(getClass().getResource("image/g3.png."));
                g5= new  JButton(img3);
		g5.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g5.setBounds(620,210,220,170);
                g5.addActionListener(this);
		p.add(g5);
                 
				 
                g6= new  JButton(" Name :G3");
		g6.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		g6.setForeground(Color.white);
		g6.setBackground(null);
		g6.setBounds(650,400,150,20);
		g6.setBorder(null);
                g6.addActionListener(this);
		p.add(g6);


                img4 =new ImageIcon(getClass().getResource("image/g4.png."));
                g7= new  JButton(img4);
		g7.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g7.setBounds(910,210,220,170);
                g7.addActionListener(this);
		p.add(g7);
                  
	        g8= new  JButton(" Name :G4");
		g8.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		g8.setForeground(Color.white);
		g8.setBackground(null);
		g8.setBounds(910,400,150,20);
		g8.setBorder(null);
                g8.addActionListener(this);
		p.add(g8);  
				  
				  
		img5 =new ImageIcon(getClass().getResource("image/g5.jpg"));
                g9= new  JButton(img5);
		g9.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g9.setBounds(50,450,210,170);
                g9.addActionListener(this);
		p.add(g9); 
				 
				 
	        g10= new  JButton(" Name :G5");
	        g10.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		g10.setForeground(Color.white);
		g10.setBackground(null);
		g10.setBounds(70,640,150,20);
		g10.setBorder(null);
                g10.addActionListener(this);
		p.add(g10); 
				 
				 
                img6 =new ImageIcon(getClass().getResource("image/g6.png."));
                g11= new  JButton(img6);
		g11.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g11.setBounds(330,450,210,180);
                g11.addActionListener(this);
		p.add(g11);
				 
        	g12= new  JButton(" Name :G6");
                g12.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		g12.setForeground(Color.white);
		g12.setBackground(null);
		g12.setBounds(350,640,150,20);
		g12.setBorder(null);
                g12.addActionListener(this);
		p.add(g12); 
				 
				 
		img7 =new ImageIcon(getClass().getResource("image/g7.png."));
                g13= new  JButton(img7);
		g13.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g13.setBounds(620,450,210,180);
                g13.addActionListener(this);
		p.add(g13);	 
				 
				 
	        g14= new  JButton(" Name :G7");
	        g14.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		g14.setForeground(Color.white);
		g14.setBackground(null);
		g14.setBounds(640,640,150,20);
		g14.setBorder(null);
                g14.addActionListener(this);
		p.add(g14); 
				 
				 
                img8 =new ImageIcon(getClass().getResource("image/g8.png"));
                g15= new  JButton(img8);
		g15.setFont(new Font("Serif",Font.PLAIN,15));
		//g1.setForeground(Color.WHITE);
		g15.setBounds(910,450,210,180);
                g15.addActionListener(this);
		p.add(g15);
                
                g16= new  JButton(" Name :G8");
		g16.setFont(new Font("Gill Sans MT",Font.PLAIN,20));
		g16.setForeground(Color.white);
		g16.setBackground(null);
		g16.setBounds(940,640,150,20);
		g16.setBorder(null);
                g16.addActionListener(this);
		p.add(g16);
                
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
            
             else if(ae.getSource()==birth ){
            Gallery5 g5 = new Gallery5 ();
            this.setVisible(false);
            g5.setVisible(true);
            }
 
             else if(ae.getSource()== wedd ){
            Gallery6 g6 = new Gallery6();
            this.setVisible(false);
            g6.setVisible(true);
            }
            else if(ae.getSource()== aboutb ){
            AboutUS a = new AboutUS();
            this.setVisible(false);
            a.setVisible(true);
            }
            
            else if(ae.getSource()== g3 ){
            NameG1 g1 = new NameG1();
            this.setVisible(false);
            g1.setVisible(true);
            }
            else if(ae.getSource()== g2 ){
            NameG1 g2 = new NameG1();
            this.setVisible(false);
            g2.setVisible(true);
            }
             else if(ae.getSource()== g1 ){
            NameG2 g3 = new NameG2();
            this.setVisible(false);
            g3.setVisible(true);
            }
            else if(ae.getSource()== g4 ){
            NameG2 g4 = new NameG2();
            this.setVisible(false);
            g4.setVisible(true);
            }
             else if(ae.getSource()== g5 ){
            NameG3 g5 = new NameG3();
            this.setVisible(false);
            g5.setVisible(true);
            } 
             else if(ae.getSource()== g6 ){
            NameG3 g6 = new NameG3();
            this.setVisible(false);
            g6.setVisible(true);
            }
            else if(ae.getSource()== g7 ){
            NameG4 g7 = new NameG4();
            this.setVisible(false);
            g7.setVisible(true);
            }
            else if(ae.getSource()== g8 ){
            NameG4 g8 = new NameG4();
            this.setVisible(false);
            g8.setVisible(true);
            }
            else if(ae.getSource()== g9 ){
            NameG5 g9 = new NameG5();
            this.setVisible(false);
            g9.setVisible(true);
            }
            else if(ae.getSource()== g10 ){
            NameG5 g10 = new NameG5();
            this.setVisible(false);
            g10.setVisible(true);
            }
            else if(ae.getSource()== g11 ){
            NameG6 g11 = new NameG6();
            this.setVisible(false);
            g11.setVisible(true);
            }
            else if(ae.getSource()== g12 ){
            NameG6 g12 = new NameG6();
            this.setVisible(false);
            g12.setVisible(true);
            }
            else if(ae.getSource()== g13 ){
            NameG7 g13 = new NameG7();
            this.setVisible(false);
            g13.setVisible(true);
            }
            else if(ae.getSource()== g14 ){
            NameG7 g14 = new NameG7();
            this.setVisible(false);
            g14.setVisible(true);
            }
            
            else if(ae.getSource()== g15 ){
            NameG8 g15 = new NameG8();
            this.setVisible(false);
            g15.setVisible(true);
            }
             else if(ae.getSource()== g16 ){
            NameG8 g16 = new NameG8();
            this.setVisible(false);
            g16.setVisible(true);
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