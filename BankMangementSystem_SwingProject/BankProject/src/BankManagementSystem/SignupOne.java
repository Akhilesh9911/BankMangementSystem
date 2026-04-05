package BankManagementSystem;

import javax.swing.*;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;

public class SignupOne extends JFrame implements ActionListener {

    JTextField nameField, fatherNameField, emailField, addressField, cityField, stateField, pincodeField;
    JRadioButton maleBtn, femaleBtn, marriedBtn, unmarriedBtn, otherMaritalBtn;
    JDateChooser dobChooser;
    JButton nextBtn;
    long formNumber;

    SignupOne() {
        setTitle("New Account - Personal Details (Page 1 of 3)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        Random rand = new Random();
        formNumber = Math.abs(rand.nextLong() % 9000L) + 1000L;

        JLabel formTitle = new JLabel("APPLICATION FORM NO. " + formNumber);
        formTitle.setFont(new Font("SansSerif", Font.BOLD, 26));
        formTitle.setForeground(new Color(37, 99, 235));
        formTitle.setBounds(100, 20, 600, 40);
        add(formTitle);

        JLabel sectionTitle = new JLabel("Personal Details");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        sectionTitle.setForeground(new Color(60, 60, 60));
        sectionTitle.setBounds(100, 70, 300, 28);
        add(sectionTitle);

        JSeparator sep = new JSeparator();
        sep.setBounds(100, 100, 620, 2);
        add(sep);

        int startY = 120;
        int gap = 52;

        addLabel("Full Name *", 100, startY);
        nameField = addField(300, startY);

        addLabel("Father's Name *", 100, startY + gap);
        fatherNameField = addField(300, startY + gap);

        addLabel("Date of Birth *", 100, startY + gap * 2);
        dobChooser = new JDateChooser();
        dobChooser.setBounds(300, startY + gap * 2, 380, 30);
        add(dobChooser);

        addLabel("Gender *", 100, startY + gap * 3);
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        styleRadio(maleBtn, 300, startY + gap * 3);
        styleRadio(femaleBtn, 400, startY + gap * 3);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);

        addLabel("Email Address *", 100, startY + gap * 4);
        emailField = addField(300, startY + gap * 4);

        addLabel("Marital Status *", 100, startY + gap * 5);
        marriedBtn = new JRadioButton("Married");
        unmarriedBtn = new JRadioButton("Unmarried");
        otherMaritalBtn = new JRadioButton("Other");
        styleRadio(marriedBtn, 300, startY + gap * 5);
        styleRadio(unmarriedBtn, 420, startY + gap * 5);
        styleRadio(otherMaritalBtn, 560, startY + gap * 5);
        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(marriedBtn);
        maritalGroup.add(unmarriedBtn);
        maritalGroup.add(otherMaritalBtn);

        addLabel("Address *", 100, startY + gap * 6);
        addressField = addField(300, startY + gap * 6);

        addLabel("City *", 100, startY + gap * 7);
        cityField = addField(300, startY + gap * 7);

        addLabel("State *", 100, startY + gap * 8);
        stateField = addField(300, startY + gap * 8);

        addLabel("Pin Code *", 100, startY + gap * 9);
        pincodeField = addField(300, startY + gap * 9);

        nextBtn = new JButton("Next →");
        nextBtn.setBounds(590, startY + gap * 10 + 10, 110, 35);
        nextBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        nextBtn.setBackground(new Color(37, 99, 235));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setFocusPainted(false);
        nextBtn.setBorderPainted(false);
        nextBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nextBtn.addActionListener(this);
        add(nextBtn);

        setSize(800, 780);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        label.setForeground(new Color(70, 70, 70));
        label.setBounds(x, y, 180, 28);
        add(label);
    }

    private JTextField addField(int x, int y) {
        JTextField field = new JTextField();
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBounds(x, y, 380, 30);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));
        add(field);
        return field;
    }

    private void styleRadio(JRadioButton btn, int x, int y) {
        btn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btn.setBackground(Color.WHITE);
        btn.setBounds(x, y, 110, 28);
        add(btn);
    }

    public void actionPerformed(ActionEvent ae) {
        String name = nameField.getText().trim();
        String fatherName = fatherNameField.getText().trim();
        String dob = ((JTextField) dobChooser.getDateEditor().getUiComponent()).getText();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();
        String city = cityField.getText().trim();
        String state = stateField.getText().trim();
        String pincode = pincodeField.getText().trim();

        String gender = maleBtn.isSelected() ? "Male" : (femaleBtn.isSelected() ? "Female" : null);
        String marital = marriedBtn.isSelected() ? "Married" : (unmarriedBtn.isSelected() ? "Unmarried" : (otherMaritalBtn.isSelected() ? "Other" : null));

        if (name.isEmpty() || fatherName.isEmpty() || email.isEmpty() || address.isEmpty() || city.isEmpty() || state.isEmpty() || pincode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields.", "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (gender == null) {
            JOptionPane.showMessageDialog(this, "Please select a gender.", "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (marital == null) {
            JOptionPane.showMessageDialog(this, "Please select marital status.", "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Conn conn = new Conn();
        try {
            PreparedStatement ps = conn.prepare(
                "INSERT INTO signup (formno, name, fname, dob, gender, email, marital, address, city, state, pincode) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );
            ps.setString(1, "" + formNumber);
            ps.setString(2, name);
            ps.setString(3, fatherName);
            ps.setString(4, dob);
            ps.setString(5, gender);
            ps.setString(6, email);
            ps.setString(7, marital);
            ps.setString(8, address);
            ps.setString(9, city);
            ps.setString(10, state);
            ps.setString(11, pincode);
            ps.executeUpdate();

            setVisible(false);
            new SignupTwo("" + formNumber).setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to save data. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            conn.close();
        }
    }

    public static void main(String[] args) {
        new SignupOne();
    }
}
