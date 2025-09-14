
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import java.io.FileWriter;


public class SignUpPage extends JFrame implements ActionListener  {
                JPanel p;
                JLabel namel1,namel2,emal,phl,passl,cpassl,agl1,agl2,l1;
		JTextField t1,t2,t3,t4;
		JButton confb,backb,logob; 
                JPasswordField passf1,passf2;
                ImageIcon img;
                JRadioButton male,female,other ;
                ButtonGroup grp;
                JCheckBox agreecbox;
                
public SignUpPage() {                
                super(" Creat Account page");
                this.setBounds(500,100,600,700);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);
                
                p = new JPanel();
		p.setSize(new Dimension(450,280));
		p.setBackground(new Color(51,63,80));
		p.setLayout(null);
                
                img =new ImageIcon(getClass().getResource("image/logo1.png"));
                logob =new JButton(img);
                logob.setBounds(50,140,150,200);
                logob.setBackground(null);
                logob.setBorder(null);
                 logob.addActionListener(this);
                p.add(logob);
                
                namel1= new JLabel("First Name");
		namel1.setFont(new Font("Serif",Font.PLAIN,15));
		namel1.setForeground(Color.WHITE);
		namel1.setBounds(250,10,150,30);
		p.add(namel1);
                
                
                t1 = new JTextField();
		t1.setBounds(250,40,150,25);
		p.add(t1);
                
                namel2= new JLabel("Last Name");
		namel2.setFont(new Font("Serif",Font.PLAIN,15));
		namel2.setForeground(Color.WHITE);
		namel2.setBounds(410,10,150,30);
		p.add(namel2);
                
		t2 = new JTextField();
		t2.setBounds(410,40,150,25);
		p.add(t2);
                
                emal = new JLabel("Email");
		emal.setFont(new Font("Serif",Font.PLAIN,15));
		emal.setForeground(Color.WHITE);
		emal.setBounds(250,80,150,20);
		p.add(emal);
                
                t3 = new JTextField();
		t3.setBounds(250,110,150,25);
		p.add(t3);
                
                phl= new JLabel("Phone Number");
		phl.setFont(new Font("Serif",Font.PLAIN,15));
		phl.setForeground(Color.WHITE);
		phl.setBounds(250,150,150,20);
		p.add(phl);
                
                t4= new JTextField();
		t4.setBounds(250,180,150,25);
		p.add(t4);
                
                passl= new  JLabel("Password");
		passl.setFont(new Font("Serif",Font.PLAIN,15));
		passl.setForeground(Color.WHITE);
		passl.setBounds(250,220,150,20);
		p.add(passl);
                
                passf1= new  JPasswordField();
		passf1.setBounds(250,250,150,25);
		p.add(passf1);
                
                cpassl= new  JLabel("Confirm Password");
		cpassl.setFont(new Font("Serif",Font.PLAIN,15));
		cpassl.setForeground(Color.WHITE);
		cpassl.setBounds(250,280,150,20);
		p.add(cpassl);
                
                passf2= new  JPasswordField();
		passf2.setBounds(250,310,150,25);
		p.add(passf2);
                
                agl1= new  JLabel("Agree to the terms of the Steam Subscriber Agreement");
		agl1.setFont(new Font("Serif",Font.PLAIN,15));
		agl1.setForeground(Color.WHITE);
		agl1.setBounds(240,350,350,20);
		p.add(agl1);
                
                agl2= new  JLabel(" and the Valve Privacy Policy.");
		agl2.setFont(new Font("Serif",Font.PLAIN,15));
		agl2.setForeground(Color.WHITE);
		agl2.setBounds(240,380,300,20);
		p.add(agl2);
                
                agreecbox =new JCheckBox("");
                agreecbox.setBounds(225,355,10,10);
                agreecbox.setBackground(Color.white);
                agreecbox.setBorder(null);
                p.add(agreecbox);
                
                confb = new JButton("Confirm");
		confb.setFont(new Font("Serif",Font.BOLD,15));
		confb.setForeground(Color.white);
                confb.setBackground(new Color(91,239,193));
		confb.setBounds(370,450,80,25);
                confb.setBorder(null);
		confb.addActionListener(this);
		p.add(confb);
                
                backb= new JButton("Back");
		backb.setFont(new Font("Serif",Font.BOLD,15));
		backb.setForeground(Color.white);
                backb.setBackground(new Color(91,239,193));
		backb.setBounds(460,450,80,25);
                backb.setBorder(null);
		backb.addActionListener(this);
		p.add(backb);
                
                grp =new ButtonGroup();
                
                l1= new  JLabel(" Select Gender");
		l1.setFont(new Font("Serif",Font.PLAIN,20));
		l1.setForeground(Color.red);
		l1.setBounds(440,150,350,20);
		p.add(l1);
                
                male = new JRadioButton("Male");
		male.setBounds(450,180,80,25);
                male.setForeground(Color.white);
                male.setBackground(null);
                male.setBorder(null);
		p.add(male);
                
                female = new JRadioButton("Female");
		female.setBounds(450,220,80,25);
                female.setForeground(Color.white);
                female.setBackground(null);
                female.setBorder(null);
		p.add(female);
                
                other = new JRadioButton("Other");
		other.setBounds(450,260,80,25);
                other.setForeground(Color.white);
                other.setBackground(null);
                other.setBorder(null);
		p.add(other);
                
                grp.add(male);
                grp.add(female);
                grp.add(other);
                this.add(p);
}          
        @Override
        public void actionPerformed(ActionEvent ae ){     
            
            if(ae.getSource()== confb){
                String firstname = t1.getText();
                String lastname = t2.getText();
                String email = t3.getText();
                String phonenumber = t4.getText();
                String password= passf1.getText();
                String confirmpassword = passf2.getText();
                
                 
                
                if (firstname.isEmpty() || lastname.isEmpty() || email.isEmpty() || phonenumber.isEmpty() || password.isEmpty() || confirmpassword.isEmpty() ) {
                    JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                            JOptionPane.WARNING_MESSAGE);
                }
                
                 else if(password.equals(confirmpassword)){
                CreatAccountPage1 c= new CreatAccountPage1 (firstname, lastname, email, phonenumber,password,confirmpassword );
                c.addAccount();
                JOptionPane.showMessageDialog(this, "Account Added");
                t1.setText("");
                t2.setText("");
                t3.setText("");
                t4.setText("");
                passf1.setText("");
                passf2.setText("");
                
            this.setVisible(false);
	   Login l1 = new Login();
	    l1.setVisible(true);			
            }
                 
            }     
            else if(ae.getSource()== backb){
            Login l2 = new Login();
            this.setVisible(false);
            l2.setVisible(true);
            }
            
           
          
            }
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            //File dir = new File("C:\\Users\\HP\\OneDrive\\Gui\\Start\\src\\start\\Data");
             //dir.mkdir();
             
          //  try{
            
           //     Formatter formatter =new Formatter("C:\\Users\\HP\\OneDrive\\Gui\\Start\\src\\start\\Data\\name.txt");
           //     formatter.format("%s %s",t1,t2);
                
             //   formatter.close();
        //}       
          ///  catch(FileNotFoundException e){
                
                
           
                
                
 

        }

        



    

