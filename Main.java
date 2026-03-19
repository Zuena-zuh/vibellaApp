package com.vibella;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        new SplashScreen(); // show the elegant intro
        createAndShowGUI(); // then open your main menu
    });
}


    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Vibella — by Zuena Devs");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(4, 1, 10, 10));

        JLabel title = new JLabel("Welcome to Vibella 💖", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 20));

        JButton fashionBtn = new JButton("Buyer Mode");
        JButton sellerBtn = new JButton("Seller Mode");
        JButton exitBtn = new JButton("Exit");

        fashionBtn.addActionListener((ActionEvent e) -> {
            new BuyerDashboard();
        });

        sellerBtn.addActionListener((ActionEvent e) -> {
            new SellerDashboard();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        frame.add(title);
        frame.add(fashionBtn);
        frame.add(sellerBtn);
        frame.add(exitBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Initialize Database
        Database.init();
    }
}
