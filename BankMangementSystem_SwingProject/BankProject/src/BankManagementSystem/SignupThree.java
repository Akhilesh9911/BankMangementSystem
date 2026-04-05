package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;

public class SignupThree extends JFrame implements ActionListener {

    JRadioButton savingsBtn, fixedDepositBtn, currentBtn, recurringBtn;
    JCheckBox atmCard, internetBanking, mobileBanking, smsAlerts, chequeBook, eStatement;
    JButton submitBtn, cancelBtn;
    String formNumber;

    SignupThree(String formNumber) {
        this.formNumber = formNumber;
        setTitle("New Account - Account Details (Page 3 of 3)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel sectionTitle = new JLabel("Account Details");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        sectionTitle.setForeground(new Color(37, 99, 235));
        sectionTitle.setBounds(100, 25, 300, 30);
        add(sectionTitle);

        JSeparator sep = new JSeparator();
        sep.setBounds(100, 58, 620, 2);
        add(sep);

        JLabel accountTypeLabel = new JLabel("Account Type *");
        accountTypeLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        accountTypeLabel.setForeground(new Color(60, 60, 60));
        accountTypeLabel.setBounds(100, 75, 200, 25);
        add(accountTypeLabel);

        savingsBtn = new JRadioButton("Savings Account");
        fixedDepositBtn = new JRadioButton("Fixed Deposit");
        currentBtn = new JRadioButton("Current Account");
        recurringBtn = new JRadioButton("Recurring Deposit");

        styleRadio(savingsBtn, 100, 105);
        styleRadio(fixedDepositBtn, 330, 105);
        styleRadio(currentBtn, 100, 140);
        styleRadio(recurringBtn, 330, 140);

        ButtonGroup accountGroup = new ButtonGroup();
        accountGroup.add(savingsBtn);
        accountGroup.add(fixedDepositBtn);
        accountGroup.add(currentBtn);
        accountGroup.add(recurringBtn);
        savingsBtn.setSelected(true);

        JPanel cardInfoPanel = new JPanel(null);
        cardInfoPanel.setBounds(100, 190, 600, 80);
        cardInfoPanel.setBackground(new Color(240, 245, 255));
        cardInfoPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 215, 255)));
        add(cardInfoPanel);

        JLabel cardInfoTitle = new JLabel("Your credentials will be auto-generated on submit:");
        cardInfoTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
        cardInfoTitle.setForeground(new Color(37, 99, 235));
        cardInfoTitle.setBounds(15, 10, 500, 20);
        cardInfoPanel.add(cardInfoTitle);

        JLabel cardInfoText = new JLabel("• 16-digit Card Number   •  4-digit PIN");
        cardInfoText.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cardInfoText.setForeground(new Color(60, 60, 60));
        cardInfoText.setBounds(15, 35, 450, 20);
        cardInfoPanel.add(cardInfoText);

        JLabel servicesLabel = new JLabel("Services Required");
        servicesLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        servicesLabel.setForeground(new Color(60, 60, 60));
        servicesLabel.setBounds(100, 290, 200, 25);
        add(servicesLabel);

        atmCard = addCheckbox("ATM Card", 100, 320);
        internetBanking = addCheckbox("Internet Banking", 350, 320);
        mobileBanking = addCheckbox("Mobile Banking", 100, 355);
        smsAlerts = addCheckbox("Email & SMS Alerts", 350, 355);
        chequeBook = addCheckbox("Cheque Book", 100, 390);
        eStatement = addCheckbox("E-Statement", 350, 390);

        JCheckBox declaration = new JCheckBox("I hereby declare that the above information is correct to the best of my knowledge.");
        declaration.setFont(new Font("SansSerif", Font.PLAIN, 13));
        declaration.setBackground(Color.WHITE);
        declaration.setBounds(100, 445, 620, 25);
        add(declaration);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(250, 500, 130, 38);
        submitBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        submitBtn.setBackground(new Color(37, 99, 235));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.setBorderPainted(false);
        submitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submitBtn.addActionListener(this);
        add(submitBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(400, 500, 130, 38);
        cancelBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        cancelBtn.setBackground(new Color(220, 53, 69));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setBorderPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        setSize(800, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void styleRadio(JRadioButton btn, int x, int y) {
        btn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btn.setBackground(Color.WHITE);
        btn.setBounds(x, y, 220, 26);
        add(btn);
    }

    private JCheckBox addCheckbox(String text, int x, int y) {
        JCheckBox cb = new JCheckBox(text);
        cb.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cb.setBackground(Color.WHITE);
        cb.setBounds(x, y, 240, 26);
        add(cb);
        return cb;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == cancelBtn) {
            setVisible(false);
            new Login().setVisible(true);
            return;
        }

        if (ae.getSource() == submitBtn) {
            String accountType = null;
            if (savingsBtn.isSelected()) accountType = "Savings Account";
            else if (fixedDepositBtn.isSelected()) accountType = "Fixed Deposit";
            else if (currentBtn.isSelected()) accountType = "Current Account";
            else if (recurringBtn.isSelected()) accountType = "Recurring Deposit";

            if (accountType == null) {
                JOptionPane.showMessageDialog(this, "Please select an account type.", "Missing Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }

            StringBuilder facilities = new StringBuilder();
            if (atmCard.isSelected()) facilities.append("ATM Card, ");
            if (internetBanking.isSelected()) facilities.append("Internet Banking, ");
            if (mobileBanking.isSelected()) facilities.append("Mobile Banking, ");
            if (smsAlerts.isSelected()) facilities.append("Email & SMS Alerts, ");
            if (chequeBook.isSelected()) facilities.append("Cheque Book, ");
            if (eStatement.isSelected()) facilities.append("E-Statement, ");

            String facilityStr = facilities.length() > 0
                ? facilities.toString().replaceAll(", $", "")
                : "None";

            Random rand = new Random();
            String cardNumber = "" + (Math.abs(rand.nextLong() % 9000000000000000L) + 1000000000000000L);
            String pin = "" + (Math.abs(rand.nextInt(9000)) + 1000);

            Conn conn = new Conn();
            try {
                PreparedStatement ps1 = conn.prepare(
                    "INSERT INTO signupthree (formno, accounttype, cardnumber, pin, facility) VALUES (?, ?, ?, ?, ?)"
                );
                ps1.setString(1, formNumber);
                ps1.setString(2, accountType);
                ps1.setString(3, cardNumber);
                ps1.setString(4, pin);
                ps1.setString(5, facilityStr);
                ps1.executeUpdate();

                PreparedStatement ps2 = conn.prepare(
                    "INSERT INTO login (formno, cardnumber, pin) VALUES (?, ?, ?)"
                );
                ps2.setString(1, formNumber);
                ps2.setString(2, cardNumber);
                ps2.setString(3, pin);
                ps2.executeUpdate();

                JOptionPane.showMessageDialog(this,
                    "Account created successfully!\n\nCard Number: " + cardNumber + "\nPIN: " + pin + "\n\nPlease save these details.",
                    "Account Created", JOptionPane.INFORMATION_MESSAGE);

                setVisible(false);
                new Login().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Failed to create account. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                conn.close();
            }
        }
    }

    public static void main(String[] args) {
        new SignupThree("1234");
    }
}
