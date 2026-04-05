package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {

    JButton backBtn;
    String pin;

    static final int SX = 119, SY = 188, SW = 283, SH = 178;

    BalanceEnquiry(String pin) {
        this.pin = pin;
        setTitle("ATM - Balance Enquiry");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(null);

        ImageIcon atmIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image scaled = atmIcon.getImage().getScaledInstance(700, 600, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(scaled));
        background.setLayout(null);
        background.setBounds(0, 0, 700, 600);
        add(background);

        JLabel heading = new JLabel("Balance Enquiry", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 15));
        heading.setForeground(Color.WHITE);
        heading.setBounds(SX, SY + 10, SW, 22);
        background.add(heading);

        int balance = 0;
        Conn conn = new Conn();
        try {
            PreparedStatement ps = conn.prepare("SELECT type, amount FROM bank WHERE pin = ?");
            ps.setString(1, pin);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int amt = rs.getInt("amount");
                balance += rs.getString("type").equals("Deposit") ? amt : -amt;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            conn.close();
        }

        JLabel availLabel = new JLabel("Available Balance:", SwingConstants.CENTER);
        availLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        availLabel.setForeground(new Color(170, 170, 170));
        availLabel.setBounds(SX, SY + 50, SW, 18);
        background.add(availLabel);

        JLabel amountLabel = new JLabel("Rs " + balance, SwingConstants.CENTER);
        amountLabel.setFont(new Font("SansSerif", Font.BOLD, 26));
        amountLabel.setForeground(new Color(80, 210, 100));
        amountLabel.setBounds(SX, SY + 72, SW, 38);
        background.add(amountLabel);

        backBtn = new JButton("Back");
        backBtn.setBounds(SX + (SW / 2) - 60, SY + 125, 120, 28);
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
        backBtn.setBackground(new Color(70, 70, 70));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setBorderPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(this);
        background.add(backBtn);

        setSize(700, 600);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Transactions(pin).setVisible(true);
    }

    public static void main(String[] args) { new BalanceEnquiry("1234"); }
}
