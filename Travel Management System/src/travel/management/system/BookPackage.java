package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class BookPackage extends JFrame implements ActionListener {

    Choice c;
    JTextField tfperson;
    String username;
    JLabel labelusername, labeltot;
    JButton checkPrice, bookPackage, back;

    BookPackage(String username) {
        this.username = username;

        setBounds(350, 200, 1100, 500);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("Book Package");

        JLabel text = new JLabel("BOOK PACKAGE");
        text.setBounds(100, 10, 200, 30);
        text.setFont(new Font("Calibri", Font.BOLD, 20));
        add(text);

        JLabel lblusername = new JLabel("Username:");
        lblusername.setBounds(40, 70, 100, 20);
        lblusername.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblusername);

        labelusername = new JLabel(username);
        labelusername.setBounds(250, 70, 200, 20);
        labelusername.setFont(new Font("Calibri", Font.BOLD, 16));
        add(labelusername);

        JLabel lblpack = new JLabel("Select Package:");
        lblpack.setBounds(40, 110, 150, 20);
        lblpack.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblpack);

        c = new Choice();
        c.add("Ultra Premium");
        c.add("Premium");
        c.add("Economy");
        c.setBounds(250, 110, 200, 20);
        c.setFont(new Font("Calibri", Font.PLAIN, 14));
        add(c);

        JLabel lblpass = new JLabel("Total Persons:");
        lblpass.setBounds(40, 150, 150, 25);
        lblpass.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lblpass);

        tfperson = new JTextField("1");
        tfperson.setBounds(250, 150, 200, 25);
        add(tfperson);

        JLabel lbltot = new JLabel("Total Price:");
        lbltot.setBounds(40, 200, 150, 25);
        lbltot.setFont(new Font("Calibri", Font.PLAIN, 16));
        add(lbltot);

        labeltot = new JLabel("");
        labeltot.setBounds(250, 200, 200, 25);
        labeltot.setFont(new Font("Calibri", Font.BOLD, 16));
        labeltot.setForeground(Color.RED);
        add(labeltot);

        checkPrice = new JButton("Check Price");
        checkPrice.setBounds(60, 280, 120, 30);
        checkPrice.setBackground(Color.BLACK);
        checkPrice.setForeground(Color.WHITE);
        checkPrice.addActionListener(this);
        add(checkPrice);

        bookPackage = new JButton("Book Package");
        bookPackage.setBounds(200, 280, 130, 30);
        bookPackage.setBackground(Color.BLACK);
        bookPackage.setForeground(Color.WHITE);
        bookPackage.addActionListener(this);
        add(bookPackage);

        back = new JButton("Back");
        back.setBounds(350, 280, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == checkPrice) {
            try {
                int persons = Integer.parseInt(tfperson.getText());
                if (persons <= 0) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number of persons.");
                    return;
                }

                int cost = 0;
                String pack = c.getSelectedItem();

                if (pack.equals("Ultra Premium")) cost = 12000;
                else if (pack.equals("Premium")) cost = 7500;
                else cost = 3999;

                cost *= persons;
                labeltot.setText("Rs " + cost);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid numeric value for persons.");
            }
        } else if (ae.getSource() == bookPackage) {
            try {
                if (labeltot.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please check the price first before booking!");
                    return;
                }

                int persons = Integer.parseInt(tfperson.getText());
                String price = labeltot.getText().replace("Rs ", "");
                String date = java.time.LocalDate.now().toString();

                Conn conn = new Conn();

                // FIX: We explicitly map our 6 values to the 6 exact columns we just created in MySQL.
                String query = "INSERT INTO bookpackage (username, package_name, duration, type, price, booking_date) VALUES (?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = conn.c.prepareStatement(query);
                ps.setString(1, username);
                ps.setString(2, c.getSelectedItem());
                ps.setString(3, String.valueOf(persons));
                ps.setString(4, "General");
                ps.setString(5, price);
                ps.setString(6, date);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "Package Booked Successfully!");
                setVisible(false);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new BookPackage("testuser");
    }
}