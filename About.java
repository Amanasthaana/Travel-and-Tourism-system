package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class About extends JFrame implements ActionListener{

    About() {
        setBounds(500, 150, 500, 550);
        setLayout(null);
        getContentPane().setBackground(Color.LIGHT_GRAY);

        JLabel l1 = new JLabel("<html><u>"+"ABOUT"+"</u></html>");
        l1.setBounds(200, 10, 100, 40);
        l1.setForeground(Color.black);
        l1.setFont(new Font("Tahome", Font.BOLD, 20));
        add(l1);

        String s = ("About Project \n"
                + "_____________                                                          \n"
                + "\n"
                + "Project Title: Travel and Tourism Management System\n" + "_________________________________________________                                                            \n"
                + "\n"
                + "Objective:\n"
                + "The objective of this project is to develop a system that automates travel-related activities\n"
                + "such as booking packages, hotels, and maintaining customer details with ease.\n"
                + "\n"
                + "Description:\n"
                + "This application helps in accessing all travel information quickly and provides\n"
                + "a platform for customers to plan their trips efficiently.\n"
                + "\n"
                + "Advantages of Project:\n"
                + "- Provides accurate and up-to-date information.\n"
                + "- Simplifies manual and documentation work.\n"
                + "- Enhances the booking process for users.\n"
                + "- User-friendly graphical interface.\n"
                + "- Secure data management with database integration.\n"
                + "- Provides warning and success messages for better interaction.\n"
                + "- Traveler’s personal and booking details can be managed effectively.\n"
                + "- Immediate booking confirmation notifications.\n"
                + "\n"
                + "Modules Included:\n"
                + "- Customer Management\n"
                + "- Hotel Management\n"
                + "- Package Management\n"
                + "- Booking and Payment Management\n"
                + "- Destination Information\n"
                + "- Invoice Generation\n"
                + "\n"
                + "Technologies Used:\n"
                + "- Frontend: Java Swing (GUI)\n"
                + "- Backend: MySQL Database\n"
                + "- IDE: NetBeans\n");

        TextArea area = new TextArea(s, 10, 40, Scrollbar.VERTICAL);
        area.setEditable(false);
        area.setBounds(20, 100, 450, 300);
        area.setBackground(Color.white);
        add(area);
        
        JButton back= new JButton("Back");
        back.setBounds(200,420,100,25);
        back.addActionListener(this);
        add(back);
        

        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        
    }

    public static void main(String[] args) {
        new About();
    }
}
