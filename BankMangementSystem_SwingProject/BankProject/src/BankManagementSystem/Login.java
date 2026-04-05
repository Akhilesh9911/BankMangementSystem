package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField cardField;
    JPasswordField pinField;
    JButton loginBtn, clearBtn, signupBtn;

    Login() {
        setTitle("Bank Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 250));

        JPanel card = new JPanel(null);
        card.setBounds(150, 80, 480, 340);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(card);

        JLabel title = new JLabel("Welcome Back");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(new Color(30, 30, 30));
        title.setBounds(150, 30, 250, 35);
        card.add(title);

        JLabel subtitle = new JLabel("Sign in to your account");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(120, 120, 120));
        subtitle.setBounds(150, 65, 220, 20);
        card.add(subtitle);

        JLabel cardLabel = new JLabel("Card Number");
        cardLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        cardLabel.setForeground(new Color(60, 60, 60));
        cardLabel.setBounds(50, 110, 150, 20);
        card.add(cardLabel);

        cardField = new JTextField();
        cardField.setBounds(50, 133, 380, 35);
        cardField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cardField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        card.add(cardField);

        JLabel pinLabel = new JLabel("PIN");
        pinLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        pinLabel.setForeground(new Color(60, 60, 60));
        pinLabel.setBounds(50, 180, 100, 20);
        card.add(pinLabel);

        pinField = new JPasswordField();
        pinField.setBounds(50, 203, 380, 35);
        pinField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        pinField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        card.add(pinField);

        loginBtn = new JButton("Sign In");
        loginBtn.setBounds(50, 260, 180, 38);
        loginBtn.setBackground(new Color(37, 99, 235));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(this);
        card.add(loginBtn);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(250, 260, 180, 38);
        clearBtn.setBackground(new Color(240, 240, 240));
        clearBtn.setForeground(new Color(60, 60, 60));
        clearBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        clearBtn.setFocusPainted(false);
        clearBtn.setBorderPainted(false);
        clearBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        clearBtn.addActionListener(this);
        card.add(clearBtn);

        JLabel signupLabel = new JLabel("Don't have an account?");
        signupLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        signupLabel.setForeground(new Color(100, 100, 100));
        signupLabel.setBounds(140, 445, 180, 20);
        add(signupLabel);

        signupBtn = new JButton("Create Account");
        signupBtn.setBounds(330, 440, 140, 28);
        signupBtn.setBackground(null);
        signupBtn.setForeground(new Color(37, 99, 235));
        signupBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        signupBtn.setBorderPainted(false);
        signupBtn.setContentAreaFilled(false);
        signupBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signupBtn.addActionListener(this);
        add(signupBtn);

        JLabel bankName = new JLabel("Indian Bank - ATM System");
        bankName.setFont(new Font("SansSerif", Font.BOLD, 15));
        bankName.setForeground(new Color(37, 99, 235));
        bankName.setBounds(220, 30, 280, 25);
        add(bankName);

        setSize(800, 520);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == clearBtn) {
            cardField.setText("");
            pinField.setText("");
            cardField.requestFocus();
            return;
        }

        if (ae.getSource() == signupBtn) {
            setVisible(false);
            new SignupOne().setVisible(true);
            return;
        }

        if (ae.getSource() == loginBtn) {
            String cardNumber = cardField.getText().trim();
            String pin = new String(pinField.getPassword()).trim();

            if (cardNumber.isEmpty() || pin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both Card Number and PIN.", "Missing Fields", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Conn conn = new Conn();
            try {
                PreparedStatement ps = conn.prepare("SELECT pin FROM login WHERE cardnumber = ? AND pin = ?");
                ps.setString(1, cardNumber);
                ps.setString(2, pin);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    setVisible(false);
                    new Transactions(pin).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Incorrect Card Number or PIN. Please try again.", "Login Failed", JOptionPane.ERROR_MESSAGE);
                    pinField.setText("");
                    pinField.requestFocus();
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error. Please check your connection.", "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                conn.close();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login());
    }
}
