package travel.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ViewPackage extends JFrame implements ActionListener {

    JButton back;
    String username;
    JTable table;

    ViewPackage(String username) {
        this.username = username;

        setBounds(350, 150, 900, 550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("View Packages");

        JLabel heading = new JLabel("Your Booked Packages");
        heading.setBounds(300, 15, 400, 35);
        heading.setFont(new Font("Calibri", Font.BOLD, 24));
        heading.setForeground(new Color(0, 120, 120));
        add(heading);

        String[] columns = {"Username", "Package Name", "Persons", "Type", "Price", "Booking Date"};
        Object[][] data = fetchPackages();

        DefaultTableModel model = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Calibri", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(0, 120, 120));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setFont(new Font("Calibri", Font.PLAIN, 14));

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(40, 70, 810, 380);
        add(sp);

        back = new JButton("Back");
        back.setBounds(390, 470, 120, 35);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    private Object[][] fetchPackages() {
        List<Object[]> rows = new ArrayList<>();
        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM bookpackage WHERE username = ?";
            PreparedStatement ps = conn.c.prepareStatement(query);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // FIX: Fetching by column index (1, 2, 3...) instead of name
                // to prevent "Unknown column" errors.
                rows.add(new Object[]{
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6)
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rows.toArray(new Object[0][0]);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new ViewPackage("testuser");
    }
}