package com.vibella;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class SplashScreen extends JWindow {

    public SplashScreen() {
        JPanel content = new GradientPanel();
        content.setLayout(new BorderLayout());

        // Try loading logo if it exists
        JLabel logoLabel;
        File logoFile = new File("src/main/resources/vibella_logo.png");
        if (logoFile.exists()) {
            ImageIcon icon = new ImageIcon(logoFile.getPath());
            Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            logoLabel = new JLabel(new ImageIcon(img));
        } else {
            logoLabel = new JLabel("Vibella", SwingConstants.CENTER);
            logoLabel.setFont(new Font("Serif", Font.BOLD, 42));
            logoLabel.setForeground(new Color(120, 60, 120));
        }

        JLabel sub = new JLabel("by Zuena Devs 💅", SwingConstants.CENTER);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 16));
        sub.setForeground(new Color(120, 60, 100));

        content.add(logoLabel, BorderLayout.CENTER);
        content.add(sub, BorderLayout.SOUTH);

        getContentPane().add(content);
        setSize(400, 250);
        setLocationRelativeTo(null);
        setOpacity(0f);
        setVisible(true);

        // Fade-in
        for (float i = 0; i <= 1.0; i += 0.05) {
            setOpacity(i);
            try {
                Thread.sleep(70);
            } catch (InterruptedException ignored) {}
        }

        // Hold briefly
        try {
            Thread.sleep(1200);
        } catch (InterruptedException ignored) {}

        dispose();
    }

    // Custom gradient background class
    static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int width = getWidth();
            int height = getHeight();

            Color color1 = new Color(255, 230, 245);  // pastel pink
            Color color2 = new Color(225, 210, 255);  // lavender
            GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, width, height);
        }
    }
}
