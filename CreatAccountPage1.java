
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CreatAccountPage1 {
    
    private String firstname;
    private String lastname;
    private String email;
    private String phonenumber;
    private String password;
    private String confirmpassword;
    private FileWriter writer;
    private Scanner sc;

    //Empty Constructor
    public CreatAccountPage1()
    {
        this.firstname="";
    }

    public CreatAccountPage1(String firstname,String lastname,String email,String phonenumber,String password,String confirmpassword)
    {
        this.firstname=firstname;
        this.lastname=lastname;
        this.email=email;
        this.phonenumber=phonenumber;
        this.password=password;
        this.confirmpassword = confirmpassword;
    }

    //setter & getter method
    public void setFirstname(String firstname) {
        this.firstname=firstname;
    }
    public void setLastname(String lastname) {
         this.lastname=lastname;
    }
    public void setEmail(String email) {
        this.email=email;
    }
    public void setPhoneumber(String userName) {
        this.phonenumber=phonenumber;
    }
    public void setPassword(String password) {
        this.password=password;
    }
    public void setConfirmpassword(String confirmpassword) {
        this.confirmpassword = confirmpassword;
    }
    public String getFirstname() {
        return firstname;
    }
    public String getLastname() {
        return lastname;
    }
    public String getEmail() {
        return email;
    }
    public String getPhoneumber() {
        return phonenumber;
    }
    public String getPassword() {
        return password;
    }
     public String getConfirmpassword() {
        return confirmpassword;
    }

    public void addAccount()
    {
        try
        {
            File file = new File("./db/Users.txt");
            file.createNewFile();
            writer  = new FileWriter(file,true);
            writer.write("First Name :"+getFirstname()+"\n");
            writer.write("Last Name :"+getLastname()+"\n");
            writer.write("Email :"+getEmail()+"\n");
            writer.write( "Password :"+getPassword()+"\n");
             writer.write("Phone Number :"+getPhoneumber()+"\n");
            writer.write( "Confirm Password :"+getConfirmpassword()+"\n");
            writer.write("===================================================================" + "\n");
            
            writer.flush();
            writer.close();
        }
        catch(IOException ioe)
        {
            ioe.printStackTrace();
        }
    }
	
	

    public boolean getAccount(String email,String password)
    {
        boolean isAuth = false;
        String path ="C:\\Users\\HP\\OneDrive\\Gui\\Start\\src\\start\\Data\\Users.txt";
       File file = new File(path);
        try{
            sc = new Scanner(file);
            while(sc.hasNextLine())
            {
                String line = sc.nextLine();
                String[] value = line.split("\t");
                if(value[2].equals(email) && value[4].equals(password))
                {
                    isAuth=true;
				try
				{
					file = new File("C:\\Users\\HP\\OneDrive\\Gui\\Start\\src\\start\\Data\\Temp.txt");
					file.createNewFile();
					writer  = new FileWriter(file,true);
					writer.write(email+"\t");
                                        writer.write( " \n");
					writer.flush();
					writer.close();
					file.deleteOnExit();
				}
				catch(IOException ioe)
				{
					ioe.printStackTrace();
				}
                }
            }
        }
        catch(IOException ioe)
        {
            ioe.printStackTrace();
        }
        return isAuth;
    }
}

