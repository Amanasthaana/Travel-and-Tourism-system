package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;


public class ViewBookedhotel extends JFrame implements ActionListener{
    JButton back;
    ViewBookedhotel(String username){
        setBounds(350,120,870,550);
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
        JLabel text= new JLabel("<html><u>"+"VIEW BOOKED HOTEL DETAILS"+"</u></html>");
        text.setFont(new Font("Tahoma",Font.BOLD,20));
        text.setBounds(70,0,400, 30);
        add(text);
        
        JLabel lblusername = new JLabel("Username:");
        lblusername.setBounds(30, 50, 150, 25);
        add(lblusername);
        
        JLabel labelusername = new JLabel();
        labelusername.setBounds(220, 50, 150, 25);
        add(labelusername);
        
        JLabel lblhotelname = new JLabel("Hotel Name:");
        lblhotelname.setBounds(30, 90, 150, 25);
        add(lblhotelname);
        
        JLabel labelhotelname = new JLabel();
        labelhotelname.setBounds(220, 90, 150, 25);
        add(labelhotelname);
        
        JLabel lbltotalperson = new JLabel("Total Persons:");
        lbltotalperson.setBounds(30, 130, 150, 25);
        add(lbltotalperson);
        
        JLabel labeltotalperson= new JLabel();
        labeltotalperson.setBounds(220, 130, 150, 25);
        add(labeltotalperson);
        
        JLabel lbltotaldays = new JLabel("Total Days:");
        lbltotaldays.setBounds(30, 170, 150, 25);
        add(lbltotaldays);
        
        JLabel labeltotaldays= new JLabel();
        labeltotaldays.setBounds(220, 170, 150, 25);
        add(labeltotaldays);
        
        JLabel lblac = new JLabel("Ac Included?:");
        lblac.setBounds(30, 210, 150, 25);
        add(lblac);
        
        JLabel labelac= new JLabel();
        labelac.setBounds(220, 210, 150, 25);
        add(labelac);
        
        JLabel lblfood = new JLabel("Food Included?:");
        lblfood.setBounds(30, 250, 150, 25);
        add(lblfood);
        
        JLabel labelfood= new JLabel();
        labelfood.setBounds(220, 250, 150, 25);
        add(labelfood);
        
        JLabel lblid = new JLabel("ID:");
        lblid.setBounds(30, 290, 150, 25);
        add(lblid);
        
        JLabel labelid= new JLabel();
        labelid.setBounds(220, 290, 150, 25);
        add(labelid);
        
        
        JLabel lblnumber = new JLabel("Number:");
        lblnumber.setBounds(30, 330, 150, 25);
        add(lblnumber);
        
        JLabel labelnumber= new JLabel();
        labelnumber.setBounds(220, 330, 150, 25);
        add(labelnumber);
        
        JLabel lblphone = new JLabel("Phone:");
        lblphone.setBounds(30, 370, 150, 25);
        add(lblphone);
        
        JLabel labelphone= new JLabel();
        labelphone.setBounds(220, 370 , 150, 25);
        add(labelphone);
        
        JLabel lbltotalcost = new JLabel("Total Cost:");
        lbltotalcost.setBounds(30, 410, 150, 25);
        add(lbltotalcost);
        
        JLabel labeltotalcost= new JLabel();
        labeltotalcost.setBounds(220, 410 , 150, 25);
        add(labeltotalcost);
        
        
        
        
        back= new JButton("Back");
        back.setBackground(Color.black);
        back.setForeground(Color.DARK_GRAY);
        back.setBounds(130, 470, 100, 25);
        back.addActionListener(this);
        add(back);
        
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/bookedDetails.jpg"));
        Image i2= i1.getImage().getScaledInstance(500, 400, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400,30,450,400);
        image.setOpaque(false);
        add(image);
        
        
        
        try{
            Conn conn = new Conn(); 
            String query= "select * from bookhotel where username= '"+username+"'";
            ResultSet rs=conn.s.executeQuery(query);
            while(rs.next()){
                labelusername.setText(rs.getString("username"));
                labelhotelname.setText(rs.getString("name"));
                labeltotalperson.setText(rs.getString("persons"));
                labeltotaldays.setText(rs.getString("days"));
                labelac.setText(rs.getString("ac"));
                labelfood.setText(rs.getString("food"));
                labelid.setText(rs.getString("ID"));
                labelnumber.setText(rs.getString("Number"));
                labelphone.setText(rs.getString("Phone"));
                labeltotalcost.setText(rs.getString("price"));
                
                
            }
        }catch(Exception e){
            
        }
        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
    }
    public static void main(String[]args){
        new ViewBookedhotel("Aman");
    }
}
