package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PinChange extends JFrame implements ActionListener {

    JPasswordField newPinField, confirmPinField;
    JButton changeBtn, backBtn;
    String pin;

    static final int SX = 119, SY = 188, SW = 283, SH = 178;

    PinChange(String pin) {
        this.pin = pin;
        setTitle("ATM - Change PIN");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(null);

        ImageIcon atmIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image scaled = atmIcon.getImage().getScaledInstance(700, 600, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(scaled));
        background.setLayout(null);
        background.setBounds(0, 0, 700, 600);
        add(background);

        JLabel heading = new JLabel("Change Your PIN", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 15));
        heading.setForeground(Color.WHITE);
        heading.setBounds(SX, SY + 8, SW, 22);
        background.add(heading);

        JLabel newLabel = new JLabel("New PIN:");
        newLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        newLabel.setForeground(new Color(180, 180, 180));
        newLabel.setBounds(SX + 12, SY + 40, 80, 18);
        background.add(newLabel);

        newPinField = new JPasswordField();
        newPinField.setBounds(SX + 100, SY + 38, SW - 115, 24);
        newPinField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        newPinField.setBackground(new Color(25, 25, 25));
        newPinField.setForeground(Color.WHITE);
        newPinField.setCaretColor(Color.WHITE);
        newPinField.setBorder(BorderFactory.createLineBorder(new Color(70, 100, 180), 1));
        background.add(newPinField);

        JLabel confirmLabel = new JLabel("Confirm:");
        confirmLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        confirmLabel.setForeground(new Color(180, 180, 180));
        confirmLabel.setBounds(SX + 12, SY + 75, 80, 18);
        background.add(confirmLabel);

        confirmPinField = new JPasswordField();
        confirmPinField.setBounds(SX + 100, SY + 73, SW - 115, 24);
        confirmPinField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        confirmPinField.setBackground(new Color(25, 25, 25));
        confirmPinField.setForeground(Color.WHITE);
        confirmPinField.setCaretColor(Color.WHITE);
        confirmPinField.setBorder(BorderFactory.createLineBorder(new Color(70, 100, 180), 1));
        background.add(confirmPinField);

        changeBtn = new JButton("Change PIN");
        changeBtn.setBounds(SX + 10, SY + 115, 125, 26);
        styleBtn(changeBtn, new Color(37, 99, 235));
        background.add(changeBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(SX + 148, SY + 115, 125, 26);
        styleBtn(backBtn, new Color(70, 70, 70));
        background.add(backBtn);

        setSize(700, 600);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setVisible(true);
    }

    private void styleBtn(JButton b, Color bg) {
        b.setFont(new Font("SansSerif", Font.BOLD, 11));
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backBtn) {
            setVisible(false);
            new Transactions(pin).setVisible(true);
            return;
        }
        if (ae.getSource() == changeBtn) {
            String newPin = new String(newPinField.getPassword()).trim();
            String confirmPin = new String(confirmPinField.getPassword()).trim();

            if (newPin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a new PIN.", "Empty Field", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (confirmPin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please confirm your new PIN.", "Empty Field", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!newPin.equals(confirmPin)) {
                JOptionPane.showMessageDialog(this, "PINs do not match. Try again.", "Mismatch", JOptionPane.ERROR_MESSAGE);
                newPinField.setText("");
                confirmPinField.setText("");
                return;
            }
            if (newPin.length() < 4) {
                JOptionPane.showMessageDialog(this, "PIN must be at least 4 digits.", "Invalid PIN", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Conn conn = new Conn();
            try {
                PreparedStatement ps1 = conn.prepare("UPDATE bank SET pin = ? WHERE pin = ?");
                ps1.setString(1, newPin); ps1.setString(2, pin); ps1.executeUpdate();

                PreparedStatement ps2 = conn.prepare("UPDATE login SET pin = ? WHERE pin = ?");
                ps2.setString(1, newPin); ps2.setString(2, pin); ps2.executeUpdate();

                PreparedStatement ps3 = conn.prepare("UPDATE signupthree SET pin = ? WHERE pin = ?");
                ps3.setString(1, newPin); ps3.setString(2, pin); ps3.executeUpdate();

                JOptionPane.showMessageDialog(this, "PIN changed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                setVisible(false);
                new Transactions(newPin).setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Failed to change PIN. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                conn.close();
            }
        }
    }

    public static void main(String[] args) { new PinChange("1234"); }
}
