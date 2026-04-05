package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Withdrawal extends JFrame implements ActionListener {

    JTextField amountField;
    JButton withdrawBtn, backBtn;
    String pin;

    static final int SX = 119, SY = 188, SW = 283, SH = 178;

    Withdrawal(String pin) {
        this.pin = pin;
        setTitle("ATM - Cash Withdrawal");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(null);

        ImageIcon atmIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image scaled = atmIcon.getImage().getScaledInstance(700, 600, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(scaled));
        background.setLayout(null);
        background.setBounds(0, 0, 700, 600);
        add(background);

        JLabel heading = new JLabel("Cash Withdrawal", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 15));
        heading.setForeground(Color.WHITE);
        heading.setBounds(SX, SY + 10, SW, 22);
        background.add(heading);

        JLabel label = new JLabel("Enter amount (Rs):", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        label.setForeground(new Color(180, 180, 180));
        label.setBounds(SX, SY + 40, SW, 18);
        background.add(label);

        amountField = new JTextField();
        amountField.setBounds(SX + 30, SY + 62, SW - 60, 28);
        amountField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        amountField.setBackground(new Color(25, 25, 25));
        amountField.setForeground(Color.WHITE);
        amountField.setCaretColor(Color.WHITE);
        amountField.setHorizontalAlignment(JTextField.CENTER);
        amountField.setBorder(BorderFactory.createLineBorder(new Color(70, 100, 180), 1));
        background.add(amountField);

        withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(SX + 10, SY + 108, 120, 28);
        styleBtn(withdrawBtn, new Color(37, 99, 235));
        background.add(withdrawBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(SX + 150, SY + 108, 120, 28);
        styleBtn(backBtn, new Color(70, 70, 70));
        background.add(backBtn);

        setSize(700, 600);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setVisible(true);
    }

    private void styleBtn(JButton b, Color bg) {
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addActionListener(this);
    }

    private int getBalance() throws SQLException {
        Conn conn = new Conn();
        int balance = 0;
        try {
            PreparedStatement ps = conn.prepare("SELECT type, amount FROM bank WHERE pin = ?");
            ps.setString(1, pin);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int amt = rs.getInt("amount");
                balance += rs.getString("type").equals("Deposit") ? amt : -amt;
            }
        } finally {
            conn.close();
        }
        return balance;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backBtn) {
            setVisible(false);
            new Transactions(pin).setVisible(true);
            return;
        }
        if (ae.getSource() == withdrawBtn) {
            String txt = amountField.getText().trim();
            if (txt.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an amount.", "Empty Field", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int amount;
            try {
                amount = Integer.parseInt(txt);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Enter a valid numeric amount.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Amount must be greater than zero.", "Invalid", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                int balance = getBalance();
                if (amount > balance) {
                    JOptionPane.showMessageDialog(this, "Insufficient balance.\nAvailable: Rs " + balance, "Insufficient Funds", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Conn conn = new Conn();
                PreparedStatement ps = conn.prepare("INSERT INTO bank (pin, date, type, amount) VALUES (?, NOW(), 'Withdrawal', ?)");
                ps.setString(1, pin);
                ps.setInt(2, amount);
                ps.executeUpdate();
                conn.close();
                JOptionPane.showMessageDialog(this, "Rs " + amount + " withdrawn successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                setVisible(false);
                new Transactions(pin).setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Transaction failed. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) { new Withdrawal("1234"); }
}
