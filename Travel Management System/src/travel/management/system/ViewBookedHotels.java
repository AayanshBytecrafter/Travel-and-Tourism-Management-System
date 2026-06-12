package travel.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ViewBookedHotels extends JFrame implements ActionListener {

    JButton back;
    String username;

    ViewBookedHotels(String username) {
        this.username = username;
        setBounds(350, 150, 950, 550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setTitle("View Booked Hotels");

        JLabel heading = new JLabel("Your Booked Hotels");
        heading.setBounds(330, 15, 400, 35);
        heading.setFont(new Font("Calibri", Font.BOLD, 24));
        heading.setForeground(new Color(0, 120, 120));
        add(heading);

        String[] columns = {"Hotel Name", "Location", "Price/Night", "Check-in", "Check-out", "Persons"};
        Object[][] data = fetchBookedHotels();

        // Using DefaultTableModel to handle layout & locking cells
        DefaultTableModel model = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setFont(new Font("Calibri", Font.PLAIN, 15));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Calibri", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(0, 120, 120));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(0, 180, 170));

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(40, 70, 860, 390);
        add(sp);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Calibri", Font.BOLD, 15));
        back.setBounds(410, 475, 120, 35);
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    private Object[][] fetchBookedHotels() {
        List<Object[]> rows = new ArrayList<>();
        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM bookedhotels WHERE username = ?";
            PreparedStatement ps = conn.c.prepareStatement(query);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                rows.add(new Object[]{
                        rs.getString("hotel_name"),
                        rs.getString("location"),
                        rs.getString("price"),
                        rs.getString("checkin"),
                        rs.getString("checkout"),
                        rs.getString("persons")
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
        new ViewBookedHotels("testuser");
    }
}