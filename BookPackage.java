package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BookPackage extends JFrame implements ActionListener {
    JLabel labelusername,labelid,labelnumber,labelphone,labeltotalprice;
    Choice cpackage;
    JTextField tftotalpersons;
    JButton checkprice,bookpackage,Back;
    String username;
    
    BookPackage(String username){
        this.username = username;
        setBounds(250,100,1100,600);
        setLayout(null);
        getContentPane().setBackground(Color.lightGray);
        
        JLabel l1= new JLabel("<html><u>"+"BOOK PACKAGE"+"</u></html>");
        l1.setBounds(100,20,300,25);
        l1.setLayout(null);
        l1.setFont(new Font("Tahoma",Font.BOLD,30));
        l1.setForeground(Color.black);
        add(l1);
        
        JLabel l2= new JLabel("Username:");
        l2.setBounds(30,100,100,25);
        l2.setLayout(null);
        l2.setFont(new Font("Tahoma",Font.PLAIN,16));
        l2.setForeground(Color.black);
        add(l2);
        
        labelusername = new JLabel();
        labelusername.setBounds(250, 100, 100, 25);
        add(labelusername);
        
        JLabel l3= new JLabel("Select Package:");
        l3.setBounds(30,150,150,25);
        l3.setLayout(null);
        l3.setFont(new Font("Tahoma",Font.PLAIN,16));
        l3.setForeground(Color.black);
        add(l3);
        
        cpackage= new Choice();
        cpackage.add("Gold Package");
        cpackage.add("Silver Package");
        cpackage.add("Bronze Package");
        cpackage.setBounds(250,150,200,25);
        add(cpackage);
        
        JLabel l4= new JLabel("Total Persons:");
        l4.setBounds(30,200,150,25);
        l4.setLayout(null);
        l4.setFont(new Font("Tahoma",Font.PLAIN,16));
        l4.setForeground(Color.black);
        add(l4);
        
        tftotalpersons = new JTextField("1");
        tftotalpersons.setBounds(250, 200, 200, 25);
        add(tftotalpersons);
        
        JLabel l5= new JLabel("ID:");
        l5.setBounds(30,250,100,25);
        l5.setLayout(null);
        l5.setFont(new Font("Tahoma",Font.PLAIN,16));
        l5.setForeground(Color.black);
        add(l5);
        
        labelid = new JLabel();
        labelid.setBounds(250, 250, 150, 25);
        add(labelid);
        
        JLabel l6= new JLabel("Number:");
        l6.setBounds(30,300,150,25);
        l6.setLayout(null);
        l6.setFont(new Font("Tahoma",Font.PLAIN,16));
        l6.setForeground(Color.black);
        add(l6);
        
        labelnumber = new JLabel();
        labelnumber.setBounds(250, 300, 100, 25);
        add(labelnumber);
        
        JLabel l7= new JLabel("Phone:");
        l7.setBounds(30,350,100,25);
        l7.setLayout(null);
        l7.setFont(new Font("Tahoma",Font.PLAIN,16));
        l7.setForeground(Color.black);
        add(l7);
        
        labelphone = new JLabel();
        labelphone.setBounds(250, 350, 100, 25);
        add(labelphone);
        
        JLabel l8= new JLabel("Total Price:");
        l8.setBounds(30,400,150,25);
        l8.setLayout(null);
        l8.setFont(new Font("Tahoma",Font.PLAIN,16));
        l8.setForeground(Color.black);
        add(l8);
        
        labeltotalprice = new JLabel();
        labeltotalprice.setBounds(250, 400, 100, 25);
        add(labeltotalprice);
        
        checkprice= new JButton("Check Price");
        checkprice.setBackground(Color.black);
        checkprice.setForeground(Color.DARK_GRAY);
        checkprice.setBounds(50, 500, 150, 25);
        checkprice.addActionListener(this);
        add(checkprice);
        
        bookpackage= new JButton("Book Package");
        bookpackage.setBackground(Color.black);
        bookpackage.setForeground(Color.DARK_GRAY);
        bookpackage.setBounds(220, 500, 150, 25);
        bookpackage.addActionListener(this);
        add(bookpackage);
        
        Back= new JButton("Back");
        Back.setBackground(Color.black);
        Back.setForeground(Color.DARK_GRAY);
        Back.setBounds(390, 500, 150, 25);
        Back.addActionListener(this);
        add(Back);
        
        try{
            Conn conn = new Conn(); 
            String query= "select * from customers where username= '"+username+"'";
            ResultSet rs=conn.s.executeQuery(query);
            while(rs.next()){
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("ID"));
                labelnumber.setText(rs.getString("Number"));
                labelphone.setText(rs.getString("Phone"));
                
                
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/bookpackage.jpg"));
        Image i2= i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(550,80,500,400);
        image.setOpaque(false);
        add(image);
        
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
    if(ae.getSource()==checkprice){
        String pack = cpackage.getSelectedItem();
        int cost = 0;

        if(pack.equals("Gold Package")){
            cost += 12000;
        } else if(pack.equals("Silver Package")){
            cost += 9000;
        } else {
            cost += 6500;
        }

        String personsText = tftotalpersons.getText();
        if (personsText == null || personsText.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter the number of persons");
            return;
        }

        int persons = Integer.parseInt(personsText);
        cost *= persons;
        labeltotalprice.setText("Rs " + cost);

    } else if(ae.getSource() == bookpackage){
        // Your booking logic here
        try{
            Conn c = new Conn();
            c.s.executeUpdate("insert into bookpackage values('"+labelusername.getText()+"','"+cpackage.getSelectedItem()+"','"+tftotalpersons.getText()+"','"+labelid.getText()+"','"+labelnumber.getText()+"','"+labelphone.getText()+"','"+labeltotalprice.getText()+"') ");
            JOptionPane.showMessageDialog(null,"Package Booked Successfully");
            setVisible(false);
        }catch(Exception e){
            e.printStackTrace();
        }
        
    } else {
        setVisible(false);
    }
}

    public static void main(String[]args){
        new BookPackage("Aman");
        
    }
    
}
