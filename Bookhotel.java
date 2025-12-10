package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Bookhotel extends JFrame implements ActionListener {

    JLabel labelusername, labelid, labelnumber, labelphone, labeltotalprice;
    Choice chotel, cac, cfood;
    JTextField tftotalpersons, tfdays;
    JButton checkprice, bookpackage, Back;
    String username;

    Bookhotel(String username) {
        this.username = username;
        setBounds(250, 100, 1100, 600);
        setLayout(null);
        getContentPane().setBackground(Color.lightGray);

        JLabel l1 = new JLabel("<html><u>" + "BOOK HOTEL" + "</u></html>");
        l1.setBounds(100, 20, 300, 25);
        l1.setLayout(null);
        l1.setFont(new Font("Tahoma", Font.BOLD, 30));
        l1.setForeground(Color.black);
        add(l1);

        JLabel l2 = new JLabel("Username:");
        l2.setBounds(30, 80, 100, 25);
        l2.setLayout(null);
        l2.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l2.setForeground(Color.black);
        add(l2);

        labelusername = new JLabel();
        labelusername.setBounds(250, 80, 100, 25);
        add(labelusername);

        JLabel l3 = new JLabel("Select Hotel:");
        l3.setBounds(30, 120, 150, 25);
        l3.setLayout(null);
        l3.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l3.setForeground(Color.black);
        add(l3);

        chotel = new Choice();
        chotel.setBounds(250, 120, 200, 25);
        add(chotel);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from hotel");
            while (rs.next()) {
                chotel.add(rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel l4 = new JLabel("Total Persons:");
        l4.setBounds(30, 160, 150, 25);
        l4.setLayout(null);
        l4.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l4.setForeground(Color.black);
        add(l4);

        tftotalpersons = new JTextField("1");
        tftotalpersons.setBounds(250, 160, 200, 25);
        add(tftotalpersons);

        JLabel lbldays = new JLabel("No. of Days:");
        lbldays.setBounds(30, 200, 150, 25);
        lbldays.setLayout(null);
        lbldays.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lbldays.setForeground(Color.black);
        add(lbldays);

        tfdays = new JTextField("1");
        tfdays.setBounds(250, 200, 200, 25);
        add(tfdays);

        JLabel lblac = new JLabel("AC/Non-AC");
        lblac.setBounds(30, 240, 150, 25);
        lblac.setLayout(null);
        lblac.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblac.setForeground(Color.black);
        add(lblac);

        cac = new Choice();
        cac.add("AC");
        cac.add("Non-AC");
        cac.setBounds(250, 240, 200, 25);
        add(cac);

        JLabel lblfood = new JLabel("Food Included");
        lblfood.setBounds(30, 280, 150, 25);
        lblfood.setLayout(null);
        lblfood.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblfood.setForeground(Color.black);
        add(lblfood);

        cfood = new Choice();
        cfood.add("Yes");
        cfood.add("No");
        cfood.setBounds(250, 280, 200, 25);
        add(cfood);

        JLabel l5 = new JLabel("ID:");
        l5.setBounds(30, 320, 100, 25);
        l5.setLayout(null);
        l5.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l5.setForeground(Color.black);
        add(l5);

        labelid = new JLabel();
        labelid.setBounds(250, 320, 150, 25);
        add(labelid);

        JLabel l6 = new JLabel("Number:");
        l6.setBounds(30, 360, 150, 25);
        l6.setLayout(null);
        l6.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l6.setForeground(Color.black);
        add(l6);

        labelnumber = new JLabel();
        labelnumber.setBounds(250, 360, 100, 25);
        add(labelnumber);

        JLabel l7 = new JLabel("Phone:");
        l7.setBounds(30, 400, 100, 25);
        l7.setLayout(null);
        l7.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l7.setForeground(Color.black);
        add(l7);

        labelphone = new JLabel();
        labelphone.setBounds(250, 400, 100, 25);
        add(labelphone);

        JLabel l8 = new JLabel("Total Price:");
        l8.setBounds(30, 440, 150, 25);
        l8.setLayout(null);
        l8.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l8.setForeground(Color.black);
        add(l8);

        labeltotalprice = new JLabel();
        labeltotalprice.setBounds(250, 440, 100, 25);
        add(labeltotalprice);

        checkprice = new JButton("Check Price");
        checkprice.setBackground(Color.black);
        checkprice.setForeground(Color.DARK_GRAY);
        checkprice.setBounds(50, 490, 150, 25);
        checkprice.addActionListener(this);
        add(checkprice);

        bookpackage = new JButton("Book Hotel");
        bookpackage.setBackground(Color.black);
        bookpackage.setForeground(Color.DARK_GRAY);
        bookpackage.setBounds(220, 490, 150, 25);
        bookpackage.addActionListener(this);
        add(bookpackage);

        Back = new JButton("Back");
        Back.setBackground(Color.black);
        Back.setForeground(Color.DARK_GRAY);
        Back.setBounds(390, 490, 150, 25);
        Back.addActionListener(this);
        add(Back);

        try {
            Conn conn = new Conn();
            String query = "select * from customers where username= '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            while (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("ID"));
                labelnumber.setText(rs.getString("Number"));
                labelphone.setText(rs.getString("Phone"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/book.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600, 400, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(500, 80, 600, 400);
        image.setOpaque(false);
        add(image);

        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == checkprice) {
            try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from hotel where name='" + chotel.getSelectedItem() + "'");
                while (rs.next()) {
                    int cost = Integer.parseInt(rs.getString("costperperson"));
                    int food = Integer.parseInt(rs.getString("foodincluded"));
                    int ac = Integer.parseInt(rs.getString("acroom"));

                    int persons = Integer.parseInt(tftotalpersons.getText());
                    int days = Integer.parseInt(tfdays.getText());

                    String acselected = cac.getSelectedItem();
                    String foodselected = cfood.getSelectedItem();

                    if (persons * days > 0) {
                        int total = 0;
                        total += acselected.equals("AC") ? ac : 0;
                        total += foodselected.equals("Yes") ? food : 0;
                        total += cost;
                        total = total * persons * days;
                        labeltotalprice.setText("Rs" + total);
                    } else {
                        JOptionPane.showMessageDialog(null, "Please enter a valid Number");
                    }

                }

                
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == bookpackage) {
            // Your booking logic here
            try {
                Conn c = new Conn();
                c.s.executeUpdate("insert into bookhotel values('" + labelusername.getText() + "','" + chotel.getSelectedItem() + "','" + tftotalpersons.getText() + "', '"+tfdays.getText()+"','"+cac.getSelectedItem()+"','"+cfood.getSelectedItem()+"','"+labelid.getText() + "','" + labelnumber.getText() + "','" + labelphone.getText() + "','" + labeltotalprice.getText() + "') ");
                JOptionPane.showMessageDialog(null, "Hotel Booked Successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Bookhotel("Aman");

    }

}
