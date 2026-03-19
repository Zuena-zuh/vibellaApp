package com.vibella;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SellerDashboard {
    public SellerDashboard() {
        JFrame frame = new JFrame("Vibella - Seller Mode");
        frame.setSize(500, 400);
        frame.setLayout(new GridLayout(6, 2, 5, 5));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField productName = new JTextField();
        JTextField productPrice = new JTextField();

        JButton addProductBtn = new JButton("Upload Product");
        JButton viewSalesBtn = new JButton("View Sales");

        frame.add(new JLabel("Username:"));
        frame.add(usernameField);
        frame.add(new JLabel("Password:"));
        frame.add(passwordField);
        frame.add(new JLabel("Product Name:"));
        frame.add(productName);
        frame.add(new JLabel("Product Price:"));
        frame.add(productPrice);
        frame.add(addProductBtn);
        frame.add(viewSalesBtn);

        addProductBtn.addActionListener(e -> {
            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());
            String name = productName.getText();
            String priceStr = productPrice.getText();

            if (user.isEmpty() || pass.isEmpty() || name.isEmpty() || priceStr.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "All fields required!");
                return;
            }

            try (Connection conn = Database.connect()) {
                PreparedStatement ps = conn.prepareStatement(
                        "SELECT id FROM sellers WHERE username=? AND password=?");
                ps.setString(1, user);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    int sellerId = rs.getInt("id");

                    PreparedStatement add = conn.prepareStatement(
                            "INSERT INTO products (seller_id, name, price) VALUES (?, ?, ?)");
                    add.setInt(1, sellerId);
                    add.setString(2, name);
                    add.setDouble(3, Double.parseDouble(priceStr));
                    add.executeUpdate();

                    JOptionPane.showMessageDialog(frame, "Product added successfully!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid login!");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        viewSalesBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                    "Demo seller total sales: $" + (int)(Math.random() * 5000));
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
