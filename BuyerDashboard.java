package com.vibella;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class BuyerDashboard {
    public BuyerDashboard() {
        JFrame frame = new JFrame("Vibella - Buyer Mode");
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        JLabel label = new JLabel("🛍️ Browse Products", SwingConstants.CENTER);
        label.setFont(new Font("Serif", Font.BOLD, 18));

        JTextArea productArea = new JTextArea();
        productArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(productArea);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> {
            productArea.setText("");
            try (Connection conn = Database.connect();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT name, price FROM products")) {

                while (rs.next()) {
                    productArea.append(rs.getString("name") + " - $" + rs.getDouble("price") + "\n");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        frame.add(label, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(refreshBtn, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
