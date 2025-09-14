
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Login extends JFrame implements ActionListener  {
                JPanel p;
                JLabel logo,singl,namel,passl,creatl;
		JTextField t1;
                JPasswordField passfield ;
		JButton logb,singb; 
                ImageIcon logoimage;
                
public Login() {                
                super("Login page");
                this.setBounds(550,100,500,600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setResizable(false);//minimize close
                
                p = new JPanel();
		p.setSize(new Dimension(450,280));
		p.setBackground(new Color(51,63,80));
		p.setLayout(null);
                
                logoimage =new ImageIcon(getClass().getResource("image/logo1.png"));
                logo =new JLabel(logoimage);
                logo.setBounds(50,140,150,150);
                logo.setBackground(Color.black);
                logo.setBorder(null);
                
                p.add(logo);
                
                singl= new JLabel("Sign in");
		singl.setFont(new Font("Serif",Font.BOLD,29));
		singl.setForeground(Color.WHITE);
		singl.setBounds(250,80,150,35);
		p.add(singl);
                
                namel= new JLabel("UserName");
		namel.setFont(new Font("Serif",Font.PLAIN,15));
		namel.setForeground(Color.WHITE);
		namel.setBounds(250,130,150,20);
		p.add(namel);
                
		t1 = new JTextField();
		t1.setBounds(250,160,180,25);
		p.add(t1);
                
                passl = new JLabel("Password");
		passl.setFont(new Font("Serif",Font.PLAIN,15));
		passl.setForeground(Color.WHITE);
		passl.setBounds(250,200,150,20);
		p.add(passl);
                
                passfield = new JPasswordField();
		passfield.setBounds(250,230,180,25);
		p.add(passfield);
                
                logb = new JButton("Log In");
		logb.setFont(new Font("Serif",Font.BOLD,15));
		logb.setForeground(Color.white);
                logb.setBackground(new Color(91,239,193));
		logb.setBounds(250,270,170,30);
                logb.addActionListener(this);
		p.add(logb);
                
                creatl= new JLabel("or Create a new account");
		creatl.setFont(new Font("Serif",Font.PLAIN,15));
		creatl.setForeground(Color.WHITE);
		creatl.setBounds(240,300,150,20);
		p.add(creatl);
                
                singb = new JButton("Sign up ?");
		singb.setFont(new Font("Serif",Font.BOLD,15));
		singb.setForeground(Color.red);
                singb.setBackground(null);
		singb.setBounds(390,300,70,25);
                singb.setBorder(null);
		singb.addActionListener(this);
		p.add(singb);
                
                //JOptionPane.showMessageDialog(null," h");
                
                this.add(p);     
}
         @Override
        public void actionPerformed(ActionEvent ae ){        
       
           if(ae.getSource()==logb){
               
           
            

               String email = t1.getText().toLowerCase(); // User Name 
                String password = passfield.getText(); // Password

                if (email.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                            JOptionPane.WARNING_MESSAGE);
                } else {

                    try {
                        String emailS ="Email :" + email;
                        String passwordS ="Password :" + password;
                        BufferedReader reader = new BufferedReader(new FileReader("C:/Users/HP/OneDrive/Gui/Start/src/start/Data/Users.txt"));

                        int totalLines = 0;
                        while (reader.readLine() != null)
                            totalLines++;
                        reader.close();

                       for (int i = 0; i <= totalLines; i++) {
                          String line = Files.readAllLines(Paths.get("C:/Users/HP/OneDrive/Gui/Start/src/start/Data/Users.txt")).get(i);
                            if (line.equals(emailS)) {
                               String line2 = Files.readAllLines(Paths.get("C:/Users/HP/OneDrive/Gui/Start/src/start/Data/Users.txt")).get((i +1));
                                if (line2.equals(passwordS)) {
                                    JOptionPane.showMessageDialog(null, "Login Successful.", "",
                                            JOptionPane.WARNING_MESSAGE);

                                    setVisible(false);
                                    Home h2 = new Home();
                                    h2.setVisible(true);
                                    break;
                                }
                            }
                        }
                    } 
                    catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Invalid User Name or Password!", "Warning!",
                                JOptionPane.WARNING_MESSAGE);
                    }
                
                           } 
                
           }
        
        if(ae.getSource()==singb){
            SignUpPage c = new SignUpPage();
            c.setVisible(true);
            this.setVisible(false);
         }
            
            //Home h = new Home();
            //this.setVisible(false);
            //h.setVisible(true);
            
        }
       
        
}

 



            
            

                   



