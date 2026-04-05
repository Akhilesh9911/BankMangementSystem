package BankManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MiniStatement extends JFrame {

    MiniStatement(String pin) {
        setTitle("Mini Statement");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 250));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(37, 99, 235));
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Mini Statement");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        topPanel.add(title, BorderLayout.WEST);

        String cardMasked = "N/A";
        int balance = 0;

        Conn conn = new Conn();
        try {
            PreparedStatement ps = conn.prepare("SELECT cardnumber FROM login WHERE pin = ?");
            ps.setString(1, pin);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String cardNum = rs.getString("cardnumber");
                if (cardNum != null && cardNum.length() >= 16) {
                    cardMasked = cardNum.substring(0, 4) + " XXXX XXXX " + cardNum.substring(12);
                } else {
                    cardMasked = cardNum;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            conn.close();
        }

        JPanel infoPanel = new JPanel(new GridLayout(2, 2, 10, 5));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(12, 20, 8, 20));
        infoPanel.setBackground(new Color(245, 245, 250));

        infoPanel.add(makeInfoLabel("Card Number:", true));
        infoPanel.add(makeInfoLabel(cardMasked, false));

        JLabel balanceKeyLabel = makeInfoLabel("Current Balance:", true);
        JLabel balanceValLabel = makeInfoLabel("Loading...", false);
        balanceValLabel.setForeground(new Color(37, 99, 235));
        balanceValLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        infoPanel.add(balanceKeyLabel);
        infoPanel.add(balanceValLabel);

        String[] columns = {"Date", "Type", "Amount (Rs)"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };

        Conn conn2 = new Conn();
        try {
            PreparedStatement ps = conn2.prepare("SELECT date, type, amount FROM bank WHERE pin = ? ORDER BY date DESC LIMIT 10");
            ps.setString(1, pin);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String type = rs.getString("type");
                int amt = rs.getInt("amount");
                if ("Deposit".equals(type)) balance += amt;
                else balance -= amt;
                model.addRow(new Object[]{rs.getString("date"), type, amt});
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            conn2.close();
        }

        balanceValLabel.setText("Rs " + balance);

        JTable table = new JTable(model);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(220, 230, 250));
        table.setSelectionBackground(new Color(200, 215, 245));
        table.setGridColor(new Color(220, 220, 230));
        table.setShowGrid(true);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 5, 15));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(new Color(245, 245, 250));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 15));

        JButton closeBtn = new JButton("Close");
        closeBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        closeBtn.setBackground(new Color(37, 99, 235));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> dispose());
        bottomPanel.add(closeBtn);

        add(topPanel, BorderLayout.NORTH);
        add(infoPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.add(infoPanel, BorderLayout.NORTH);
        mainContent.add(scrollPane, BorderLayout.CENTER);
        mainContent.add(bottomPanel, BorderLayout.SOUTH);
        mainContent.setBackground(new Color(245, 245, 250));

        add(topPanel, BorderLayout.NORTH);
        add(mainContent, BorderLayout.CENTER);

        setSize(500, 480);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JLabel makeInfoLabel(String text, boolean bold) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, 13));
        label.setForeground(bold ? new Color(60, 60, 60) : new Color(40, 40, 40));
        return label;
    }

    public static void main(String[] args) {
        new MiniStatement("1234");
    }
}
