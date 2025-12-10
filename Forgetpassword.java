package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Forgetpassword extends JFrame implements ActionListener {
    
    JTextField tfusername, tfname, tfquestion, tfanswer, tfpassword;
    JButton search, retrieve, back;
    JPanel p1;

    Forgetpassword() {
        setBounds(350, 200, 850, 300);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/forgotpassword.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(580, 40, 200, 200);
        add(image);
        
        p1 = new JPanel();
        p1.setLayout(null);
        p1.setBounds(30, 30, 500, 280);
        add(p1);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(40, 20, 100, 25);
        lblusername.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lblusername);
        
        tfusername = new JTextField();
        tfusername.setBounds(180, 20, 150, 25);
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfusername);
        
        search = new JButton("Search");
        search.setBackground(Color.BLACK);
        search.setForeground(Color.gray);
        search.setBounds(350, 20, 100, 25);
        search.addActionListener(this);
        p1.add(search);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(40, 55, 100, 25);
        lblname.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(180, 55, 150, 25);
        tfname.setBorder(BorderFactory.createEmptyBorder());
        tfname.setEditable(false);
        p1.add(tfname);
        
        JLabel lblquestion = new JLabel("Security Question");
        lblquestion.setBounds(40, 85, 150, 25);
        lblquestion.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lblquestion);
        
        tfquestion = new JTextField();
        tfquestion.setBounds(180, 85, 250, 25);
        tfquestion.setBorder(BorderFactory.createEmptyBorder());
        tfquestion.setEditable(false);
        p1.add(tfquestion);
        
        JLabel lblanswer = new JLabel("Answer");
        lblanswer.setBounds(40, 115, 150, 25);
        lblanswer.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lblanswer);
        
        tfanswer = new JTextField();
        tfanswer.setBounds(180, 115, 150, 25);
        tfanswer.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfanswer);
        
        retrieve = new JButton("Retrieve");
        retrieve.setBackground(Color.BLACK);
        retrieve.setForeground(Color.gray);
        retrieve.setBounds(350, 115, 100, 25);
        retrieve.addActionListener(this);
        p1.add(retrieve);
        
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(40, 145, 150, 25);
        lblpassword.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lblpassword);
        
        tfpassword = new JTextField();
        tfpassword.setBounds(180, 145, 150, 25);
        tfpassword.setBorder(BorderFactory.createEmptyBorder());
        tfpassword.setEditable(false);
        p1.add(tfpassword);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.gray);
        back.setBounds(170, 185, 160, 25);
        back.addActionListener(this);
        p1.add(back);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            try {
                String username = tfusername.getText();
                if (username.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter a username.");
                    return;
                }

                String query = "SELECT * FROM account WHERE username = '" + username + "'";
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);
                
                if (rs.next()) {
                    tfname.setText(rs.getString("name"));
                    tfquestion.setText(rs.getString("question"));
                    
                    // Refresh UI
                    p1.revalidate();
                    p1.repaint();
                } else {
                    JOptionPane.showMessageDialog(null, "User not found!");
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error fetching data: " + e.getMessage());
            }
            
        } else if (ae.getSource() == retrieve) {
            try {
                String username = tfusername.getText();
                String answer = tfanswer.getText();
                
                if (username.isEmpty() || answer.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter both Username and Answer.");
                    return;
                }

                String query = "SELECT * FROM account WHERE username = '" + username + "' AND answer = '" + answer + "'";
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);
                
                if (rs.next()) {
                    tfpassword.setText(rs.getString("password"));
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect answer!");
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error retrieving password: " + e.getMessage());
            }
        } else {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new Forgetpassword();
    }
}
