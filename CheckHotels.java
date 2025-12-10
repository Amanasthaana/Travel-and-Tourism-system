package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class CheckHotels extends JFrame implements Runnable {

    Thread t1;
    JLabel[] label = new JLabel[10];
    JLabel caption;
    JLayeredPane layeredPane;

    public void run() {
        String[] text = new String[]{
            "JW Marriot Hotel", "The Leela Palace", "Madarin Oriental Hotel",
            "Raddisson Blue Hotel", "Eros Hotel", "The Taj Hotel",
            "The Bay Club Hotel", "Breeze Blow Hotel", "Classico Hotel", "Happy Morning Motel"
        };

        try {
            for (int i = 0; i < 10; i++) {
                label[i].setVisible(true);
                caption.setText(text[i]);
                Thread.sleep(2500);
                label[i].setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    CheckHotels() {
        setBounds(400, 150, 800, 600);
        setTitle("Hotel Slideshow");

        layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 800, 600);
        add(layeredPane);

        // Load hotel images
        for (int i = 0; i < 10; i++) {
            ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("icons/hotel" + (i + 1) + ".jpg"));
            Image scaled = image.getImage().getScaledInstance(800, 600, Image.SCALE_SMOOTH);
            ImageIcon finalImg = new ImageIcon(scaled);

            label[i] = new JLabel(finalImg);
            label[i].setBounds(0, 0, 800, 600);
            label[i].setVisible(false);
            layeredPane.add(label[i], Integer.valueOf(0)); // base layer
        }

        // Create caption
        caption = new JLabel("", JLabel.CENTER);
        caption.setBounds(0, 500, 800, 40);
        caption.setFont(new Font("Tahoma", Font.BOLD, 25));
        caption.setForeground(Color.WHITE);
        caption.setOpaque(true);
        caption.setBackground(new Color(0, 0, 0, 150)); // semi-transparent background
        layeredPane.add(caption, Integer.valueOf(1)); // top layer

        t1 = new Thread(this);
        t1.start();

        setLayout(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CheckHotels();
    }
}
