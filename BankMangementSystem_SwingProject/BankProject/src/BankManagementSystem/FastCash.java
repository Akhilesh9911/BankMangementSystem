package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class FastCash extends JFrame implements ActionListener {

    JButton[] amountBtns;
    JButton backBtn;
    int[] amounts = {100, 500, 1000, 2000, 5000, 10000};
    String pin;

    static final int SX = 119, SY = 188, SW = 283, SH = 178;

    FastCash(String pin) {
        this.pin = pin;
        setTitle("ATM - Fast Cash");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(null);

        ImageIcon atmIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image scaled = atmIcon.getImage().getScaledInstance(700, 600, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(scaled));
        background.setLayout(null);
        background.setBounds(0, 0, 700, 600);
        add(background);

        JLabel heading = new JLabel("Fast Cash - Select Amount", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 13));
        heading.setForeground(Color.WHITE);
        heading.setBounds(SX, SY + 6, SW, 20);
        background.add(heading);

        int btnW = 128, btnH = 24, gapX = 7, gapY = 4;
        int col1X = SX + 8;
        int col2X = SX + 8 + btnW + gapX;
        int startY = SY + 32;

        amountBtns = new JButton[amounts.length];
        for (int i = 0; i < amounts.length; i++) {
            int row = i / 2;
            int col = i % 2;
            int x = (col == 0) ? col1X : col2X;
            int y = startY + row * (btnH + gapY);
            JButton btn = new JButton("Rs " + amounts[i]);
            btn.setBounds(x, y, btnW, btnH);
            btn.setFont(new Font("SansSerif", Font.BOLD, 11));
            btn.setBackground(new Color(37, 99, 235));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.addActionListener(this);
            amountBtns[i] = btn;
            background.add(btn);
        }

        backBtn = new JButton("Back");
        backBtn.setBounds(col1X + (btnW + gapX) / 2, startY + 3 * (btnH + gapY) + 4, btnW, btnH);
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 11));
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

    private int getBalance() throws SQLException {
        Conn conn = new Conn();
        int bal = 0;
        try {
            PreparedStatement ps = conn.prepare("SELECT type, amount FROM bank WHERE pin = ?");
            ps.setString(1, pin);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int a = rs.getInt("amount");
                bal += rs.getString("type").equals("Deposit") ? a : -a;
            }
        } finally {
            conn.close();
        }
        return bal;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backBtn) {
            setVisible(false);
            new Transactions(pin).setVisible(true);
            return;
        }
        for (int i = 0; i < amountBtns.length; i++) {
            if (ae.getSource() == amountBtns[i]) {
                int amount = amounts[i];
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
                    JOptionPane.showMessageDialog(this, "Rs " + amount + " dispensed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    setVisible(false);
                    new Transactions(pin).setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Transaction failed. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                return;
            }
        }
    }

    public static void main(String[] args) { new FastCash("1234"); }
}
