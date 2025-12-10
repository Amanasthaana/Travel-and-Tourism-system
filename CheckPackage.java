package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class CheckPackage extends JFrame {

    CheckPackage() {
        setBounds(350, 100, 950, 670);

        String[] package1 = {
            "GOLD PACKAGE",
            "☛ 6 Days and 7 Nights",
            "☛Airport Assistance",
            "☛Half Day City Tour",
            "☛Daily Buffet",
            "☛Soft Drinks Free",
            "☛Full Day 3 Island Cruise",
            "☛English Speaking Guide",
            "☛Hotel Included",
            "☛BOOK PACKAGE",
            "☛SUMMER SPECIAL",
            "Rs 12000/-",
            "package1.jpg"
        };

        String[] package2 = {
            "SILVER PACKAGE",
            "☛4 Days and 5 Nights",
            "☛Airport Pickup & Drop",
            "☛City Tour",
            "☛Buffet Breakfast",
            "☛1 Island Cruise",
            "☛English Speaking Guide",
            "☛Free Wi-Fi Access",
            "☛Evening Snacks",
            "☛BOOK PACKAGE",
            "☛WINTER OFFER",
            "Rs 9000/-",
            "package2.jpg"
        };

        String[] package3 = {
            "BRONZE PACKAGE",
            "☛3 Days and 2 Nights",
            "☛Pickup Service Only",
            "☛Basic City Tour",
            "☛Breakfast Included",
            "☛No Cruise",
            "☛Welcome Drink",
            "☛Evening Tea",
            "☛Basic Room Stay",
            "☛BOOK PACKAGE",
            "☛LIMITED TIME DEAL",
            "Rs 6500/-",
            "package3.jpg"
        };

        JTabbedPane tab = new JTabbedPane();
        getContentPane().setBackground(Color.gray);

        JPanel p1 = createPackage(package1);
        tab.addTab("Package 1", null, p1);

        JPanel p2 = createPackage(package2);
        tab.addTab("Package 2", null, p2);

        JPanel p3 = createPackage(package3);
        tab.addTab("Package 3", null, p3);

        add(tab);
        setVisible(true);
    }

    public JPanel createPackage(String[] pack) {
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(Color.white);

        JLabel l1 = new JLabel("<html><u>" + pack[0] + "</u></html>");
        l1.setBounds(50, 5, 300, 30);
        l1.setForeground(Color.RED);
        l1.setFont(new Font("Tahoma", Font.BOLD, 30));
        p1.add(l1);

        JLabel l2 = new JLabel(pack[1]);
        l2.setBounds(30, 60, 300, 30);
        l2.setForeground(Color.black);
        l2.setFont(new Font("Tahoma", Font.PLAIN, 20));
        p1.add(l2);

        JLabel l3 = new JLabel(pack[2]);
        l3.setBounds(30, 115, 300, 30);
        l3.setForeground(Color.blue);
        l3.setFont(new Font("Tahoma", Font.PLAIN, 20));
        p1.add(l3);

        JLabel l4 = new JLabel(pack[3]);
        l4.setBounds(30, 170, 300, 30);
        l4.setForeground(Color.black);
        l4.setFont(new Font("Tahoma", Font.PLAIN, 20));
        p1.add(l4);

        JLabel l5 = new JLabel(pack[4]);
        l5.setBounds(30, 225, 300, 30);
        l5.setForeground(Color.blue);
        l5.setFont(new Font("Tahoma", Font.PLAIN, 20));
        p1.add(l5);

        JLabel l6 = new JLabel(pack[5]);
        l6.setBounds(30, 280, 300, 30);
        l6.setForeground(Color.black);
        l6.setFont(new Font("Tahoma", Font.PLAIN, 20));
        p1.add(l6);

        JLabel l7 = new JLabel(pack[6]);
        l7.setBounds(30, 335, 300, 30);
        l7.setForeground(Color.blue);
        l7.setFont(new Font("Tahoma", Font.PLAIN, 20));
        p1.add(l7);

        JLabel l8 = new JLabel(pack[7]);
        l8.setBounds(30, 390, 300, 30);
        l8.setForeground(Color.black);
        l8.setFont(new Font("Tahoma", Font.PLAIN, 20));
        p1.add(l8);

        JLabel l9 = new JLabel(pack[8]);
        l9.setBounds(30, 445, 300, 30);
        l9.setForeground(Color.blue);
        l9.setFont(new Font("Tahoma", Font.PLAIN, 20));
        p1.add(l9);

        JLabel l10 = new JLabel(pack[9]);
        l10.setBounds(30, 490, 300, 30);
        l10.setForeground(Color.black);
        l10.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l10);

        JLabel l11 = new JLabel(pack[10]);
        l11.setBounds(30, 530, 300, 30);
        l11.setForeground(Color.MAGENTA);
        l11.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l11);

        JLabel l12 = new JLabel(pack[11]);
        l12.setBounds(400, 530, 300, 30);
        l12.setForeground(new Color(34, 139, 34)); // Forest green
        l12.setFont(new Font("Tahoma", Font.BOLD, 20));
        p1.add(l12);

        // Load and add image
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/" + pack[12]));
            Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
            ImageIcon i3 = new ImageIcon(i2);
            JLabel imageLabel = new JLabel(i3);
            imageLabel.setBounds(400, 60, 500, 300);
            p1.add(imageLabel);
        } catch (Exception e) {
            System.out.println("Image not found: " + pack[12]);
        }

        return p1;
    }

    public static void main(String[] args) {
        new CheckPackage();
    }
}
