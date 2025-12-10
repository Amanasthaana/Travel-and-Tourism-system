
package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener {
    String username;
    JButton addpersonalDetails,viewPersonalDetails,updatePersonalDetails,
            checkPackages,bookPackages,viewPackages,viewhotels,destinations,
            bookhotel,viewbookedhotel,payment,calculator,about,deletePersonalDetails;
    Dashboard(String username){
        this.username=username;
     //   setBounds(0,0,1600,1000);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);
        
        JPanel p1= new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(0,0,102));
        p1.setBounds(0, 0, 1600, 65);
        add(p1);
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/dashboard.png"));
        Image i2=i1.getImage().getScaledInstance(70,70,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel icon = new JLabel(i3);
        icon.setBounds(5,0,70,70);
        p1.add(icon);
        
        JLabel heading= new JLabel("DASHBOARD");
        heading.setBounds(80,10,300,40);
        heading.setFont(new Font("Tahoma",Font.BOLD,30));
        heading.setForeground(Color.white);
        p1.add(heading);
        
        JPanel p2= new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(0,0,102));
        p2.setBounds(0, 65, 300, 900);
        add(p2);
        
        addpersonalDetails= new JButton("Add Personal Details");
        addpersonalDetails.setBounds(0,0,300,50);
        addpersonalDetails.setBackground(new Color(0,0,102));
        addpersonalDetails.setForeground(Color.black);
        addpersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,16));
        addpersonalDetails.setMargin(new Insets(0,0,0,80));
        addpersonalDetails.addActionListener(this);
        p2.add(addpersonalDetails);
        
        updatePersonalDetails= new JButton("Update Personal Details");
        updatePersonalDetails.setBounds(0,50,300,50);
        updatePersonalDetails.setBackground(new Color(0,0,102));
        updatePersonalDetails.setForeground(Color.black);
        updatePersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,16));
        updatePersonalDetails.setMargin(new Insets(0,0,0,60));
        updatePersonalDetails.addActionListener(this);
        p2.add(updatePersonalDetails);
        
        viewPersonalDetails= new JButton("View Personal Details");
        viewPersonalDetails.setBounds(0,100,300,50);
        viewPersonalDetails.setBackground(new Color(0,0,102));
        viewPersonalDetails.setForeground(Color.black);
        viewPersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,16));
        viewPersonalDetails.setMargin(new Insets(0,0,0,75));
        viewPersonalDetails.addActionListener(this);
        p2.add(viewPersonalDetails);
        
        deletePersonalDetails= new JButton("Delete Personal Details");
        deletePersonalDetails.setBounds(0,150,300,50);
        deletePersonalDetails.setBackground(new Color(0,0,102));
        deletePersonalDetails.setForeground(Color.black);
        deletePersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,16));
        deletePersonalDetails.setMargin(new Insets(0,0,0,70));
        deletePersonalDetails.addActionListener(this);
        p2.add(deletePersonalDetails);
        
        checkPackages= new JButton("Check Packages");
        checkPackages.setBounds(0,200,300,50);
        checkPackages.setBackground(new Color(0,0,102));
        checkPackages.setForeground(Color.black);
        checkPackages.setFont(new Font("Tahoma",Font.PLAIN,16));
        checkPackages.setMargin(new Insets(0,0,0,120));
        checkPackages.addActionListener(this);
        p2.add(checkPackages);
        
        bookPackages= new JButton("Book Packages");
        bookPackages.setBounds(0,250,300,50);
        bookPackages.setBackground(new Color(0,0,102));
        bookPackages.setForeground(Color.black);
        bookPackages.setFont(new Font("Tahoma",Font.PLAIN,16));
        bookPackages.setMargin(new Insets(0,0,0,125));
        bookPackages.addActionListener(this);
        p2.add(bookPackages);
        
        viewPackages= new JButton("View Packages");
        viewPackages.setBounds(0,300,300,50);
        viewPackages.setBackground(new Color(0,0,102));
        viewPackages.setForeground(Color.black);
        viewPackages.setFont(new Font("Tahoma",Font.PLAIN,16));
        viewPackages.setMargin(new Insets(0,0,0,125));
        viewPackages.addActionListener(this);
        p2.add(viewPackages);
        
        viewhotels= new JButton("View Hotels");
        viewhotels.setBounds(0,350,300,50);
        viewhotels.setBackground(new Color(0,0,102));
        viewhotels.setForeground(Color.black);
        viewhotels.setFont(new Font("Tahoma",Font.PLAIN,16));
        viewhotels.setMargin(new Insets(0,0,0,145));
        viewhotels.addActionListener(this);
        p2.add(viewhotels);
        
        bookhotel= new JButton("Book Hotel");
        bookhotel.setBounds(0,400,300,50);
        bookhotel.setBackground(new Color(0,0,102));
        bookhotel.setForeground(Color.black);
        bookhotel.setFont(new Font("Tahoma",Font.PLAIN,16));
        bookhotel.setMargin(new Insets(0,0,0,150));
        bookhotel.addActionListener(this);
        p2.add(bookhotel);
        
        viewbookedhotel= new JButton("View Booked Hotel");
        viewbookedhotel.setBounds(0,450,300,50);
        viewbookedhotel.setBackground(new Color(0,0,102));
        viewbookedhotel.setForeground(Color.black);
        viewbookedhotel.setFont(new Font("Tahoma",Font.PLAIN,16));
        viewbookedhotel.setMargin(new Insets(0,0,0,95));
        viewbookedhotel.addActionListener(this);
        p2.add(viewbookedhotel);
        
        destinations= new JButton("Destinations");
        destinations.setBounds(0,500,300,50);
        destinations.setBackground(new Color(0,0,102));
        destinations.setForeground(Color.black);
        destinations.setFont(new Font("Tahoma",Font.PLAIN,16));
        destinations.setMargin(new Insets(0,0,0,140));
        destinations.addActionListener(this);
        p2.add(destinations);
        
        payment= new JButton("Payment");
        payment.setBounds(0,550,300,50);
        payment.setBackground(new Color(0,0,102));
        payment.setForeground(Color.black);
        payment.setFont(new Font("Tahoma",Font.PLAIN,16));
        payment.setMargin(new Insets(0,0,0,165));
        payment.addActionListener(this);
        p2.add(payment);
        
        calculator= new JButton("Calculator");
        calculator.setBounds(0,600,300,50);
        calculator.setBackground(new Color(0,0,102));
        calculator.setForeground(Color.black);
        calculator.setFont(new Font("Tahoma",Font.PLAIN,16));
        calculator.setMargin(new Insets(0,0,0,155));
        calculator.addActionListener(this);
        p2.add(calculator);
        
         about= new JButton("About");
        about.setBounds(0,650,300,50);
        about.setBackground(new Color(0,0,102));
        about.setForeground(Color.black);
        about.setFont(new Font("Tahoma",Font.PLAIN,16));
        about.addActionListener(this);
        about.setMargin(new Insets(0,0,0,180));
        
        p2.add(about);
        
        ImageIcon i4= new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i5=i4.getImage().getScaledInstance(1650,1000,Image.SCALE_DEFAULT);
        ImageIcon i6=new ImageIcon(i5);
        JLabel image = new JLabel(i6);
        image.setBounds(0,0,1650,1000);
        add(image);
        
        JLabel text = new JLabel("Travel and Tourism Management System", SwingConstants.CENTER);
        text.setBounds(250,50,1200,80);
        text.setForeground(new Color(25, 25, 112)); // Dark Blue for elegance
        text.setOpaque(true);
        text.setFont(new Font("Serif",Font.ITALIC,55));
        text.setBackground(new Color(240, 248, 255)); // Light Blue background for contrast
        text.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 3, true));
        image.add(text);
        
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==addpersonalDetails){
            new Addcustomer(username);
        }else if (ae.getSource()==viewPersonalDetails){
            new Viewcustomer(username);
        }else if (ae.getSource()==updatePersonalDetails){
            new Updatepcustomer(username);
        }else if (ae.getSource()==checkPackages){
            new CheckPackage();
            
        }else if (ae.getSource()==bookPackages){
            new BookPackage(username);
        }else if(ae.getSource()==viewPackages){
            new Viewpackage(username);
            
        }else if (ae.getSource()==viewhotels){
            new CheckHotels();
        }else if (ae.getSource()==destinations){
            new Destination();
        }else if (ae.getSource()==bookhotel){
            new Bookhotel(username);
        }else if(ae.getSource()==viewbookedhotel){
            new ViewBookedhotel(username);
        }else if(ae.getSource()==payment){
            new Payment();
        }else if(ae.getSource()==calculator){
            try{
                Runtime.getRuntime().exec("open -a Calculator");
            }catch(Exception e){
                e.printStackTrace();
            }
        }else if(ae.getSource()==about){
            new About();
        }else if(ae.getSource()==deletePersonalDetails){
            new DeleteDetails(username);
        }
        
    }
    public static void main (String[] args){
        new Dashboard("");
    }
}
