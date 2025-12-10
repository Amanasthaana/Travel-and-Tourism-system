package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class Viewpackage extends JFrame implements ActionListener {

    JButton back;

    Viewpackage(String username) {
        setBounds(350, 120, 870, 500);
        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel text = new JLabel("<html><u>" + "VIEW PACKAGE DETAILS" + "</u></html>");
        text.setFont(new Font("Tahoma", Font.BOLD, 20));
        text.setBounds(70, 0, 300, 30);
        add(text);

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(30, 50, 150, 25);
        add(lblusername);

        JLabel labelusername = new JLabel();
        labelusername.setBounds(220, 50, 150, 25);
        add(labelusername);

        JLabel lblpackage = new JLabel("Package");
        lblpackage.setBounds(30, 90, 150, 25);
        add(lblpackage);

        JLabel labelpackage = new JLabel();
        labelpackage.setBounds(220, 90, 150, 25);
        add(labelpackage);

        JLabel lbltotalpersons = new JLabel("Total Persons");
        lbltotalpersons.setBounds(30, 130, 150, 25);
        add(lbltotalpersons);

        JLabel labeltotalpersons = new JLabel();
        labeltotalpersons.setBounds(220, 130, 150, 25);
        add(labeltotalpersons);

        JLabel lblid = new JLabel("ID");
        lblid.setBounds(30, 170, 150, 25);
        add(lblid);

        JLabel labelid = new JLabel();
        labelid.setBounds(220, 170, 150, 25);
        add(labelid);

        JLabel lblnumber = new JLabel("Number");
        lblnumber.setBounds(30, 210, 150, 25);
        add(lblnumber);

        JLabel labelnumber = new JLabel();
        labelnumber.setBounds(220, 210, 150, 25);
        add(labelnumber);

        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(30, 250, 150, 25);
        add(lblphone);

        JLabel labelphone = new JLabel();
        labelphone.setBounds(220, 250, 150, 25);
        add(labelphone);

        JLabel lbltotalprice = new JLabel("Total Price");
        lbltotalprice.setBounds(30, 290, 150, 25);
        add(lbltotalprice);

        JLabel labeltotalprice = new JLabel();
        labeltotalprice.setBounds(220, 290, 150, 25);
        add(labeltotalprice);

        back = new JButton("Back");
        back.setBackground(Color.black);
        back.setForeground(Color.DARK_GRAY);
        back.setBounds(130, 360, 100, 25);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bookedDetails.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 400, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 20, 450, 400);
        image.setOpaque(false);
        add(image);

        try {
            Conn conn = new Conn();
            String query = "select * from bookpackage where username= '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            while (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelpackage.setText(rs.getString("package")); // all lowercase
                labeltotalpersons.setText(rs.getString("totalpersons")); // no space
                labelid.setText(rs.getString("id"));
                labelnumber.setText(rs.getString("number"));
                labelphone.setText(rs.getString("phone"));
                labeltotalprice.setText(rs.getString("totalprice")); // no space

            }
        } catch (Exception e) {

        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new Viewpackage("");
    }
}
