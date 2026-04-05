package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SignupTwo extends JFrame implements ActionListener {

    JTextField panField, aadharField;
    JRadioButton seniorYes, seniorNo, existingYes, existingNo;
    JComboBox<String> religionBox, categoryBox, incomeBox, educationBox, occupationBox;
    JButton nextBtn;
    String formNumber;

    SignupTwo(String formNumber) {
        this.formNumber = formNumber;
        setTitle("New Account - Additional Details (Page 2 of 3)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel sectionTitle = new JLabel("Additional Details");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        sectionTitle.setForeground(new Color(37, 99, 235));
        sectionTitle.setBounds(100, 25, 300, 30);
        add(sectionTitle);

        JSeparator sep = new JSeparator();
        sep.setBounds(100, 58, 620, 2);
        add(sep);

        int y = 75;
        int gap = 50;

        addLabel("Religion:", 100, y);
        religionBox = addCombo(new String[]{"Hindu", "Muslim", "Sikh", "Christian", "Other"}, 300, y);

        addLabel("Category:", 100, y + gap);
        categoryBox = addCombo(new String[]{"General", "OBC", "SC", "ST", "Other"}, 300, y + gap);

        addLabel("Annual Income:", 100, y + gap * 2);
        incomeBox = addCombo(new String[]{"Below 1,50,000", "1,50,001 - 2,50,000", "2,50,001 - 5,00,000", "5,00,001 - 10,00,000", "Above 10,00,000"}, 300, y + gap * 2);

        addLabel("Education:", 100, y + gap * 3);
        educationBox = addCombo(new String[]{"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Other"}, 300, y + gap * 3);

        addLabel("Occupation:", 100, y + gap * 4);
        occupationBox = addCombo(new String[]{"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"}, 300, y + gap * 4);

        addLabel("PAN Number:", 100, y + gap * 5);
        panField = addTextField(300, y + gap * 5);

        addLabel("Aadhar Number:", 100, y + gap * 6);
        aadharField = addTextField(300, y + gap * 6);

        addLabel("Senior Citizen:", 100, y + gap * 7);
        seniorYes = new JRadioButton("Yes");
        seniorNo = new JRadioButton("No");
        styleRadio(seniorYes, 300, y + gap * 7);
        styleRadio(seniorNo, 380, y + gap * 7);
        ButtonGroup sg = new ButtonGroup();
        sg.add(seniorYes);
        sg.add(seniorNo);
        seniorNo.setSelected(true);

        addLabel("Existing Account:", 100, y + gap * 8);
        existingYes = new JRadioButton("Yes");
        existingNo = new JRadioButton("No");
        styleRadio(existingYes, 300, y + gap * 8);
        styleRadio(existingNo, 380, y + gap * 8);
        ButtonGroup eg = new ButtonGroup();
        eg.add(existingYes);
        eg.add(existingNo);
        existingNo.setSelected(true);

        nextBtn = new JButton("Next →");
        nextBtn.setBounds(590, y + gap * 9 + 10, 110, 35);
        nextBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        nextBtn.setBackground(new Color(37, 99, 235));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setFocusPainted(false);
        nextBtn.setBorderPainted(false);
        nextBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nextBtn.addActionListener(this);
        add(nextBtn);

        setSize(800, 660);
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

    private JTextField addTextField(int x, int y) {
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

    private JComboBox<String> addCombo(String[] items, int x, int y) {
        JComboBox<String> box = new JComboBox<>(items);
        box.setFont(new Font("SansSerif", Font.PLAIN, 13));
        box.setBounds(x, y, 380, 30);
        box.setBackground(Color.WHITE);
        add(box);
        return box;
    }

    private void styleRadio(JRadioButton btn, int x, int y) {
        btn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btn.setBackground(Color.WHITE);
        btn.setBounds(x, y, 80, 28);
        add(btn);
    }

    public void actionPerformed(ActionEvent ae) {
        String pan = panField.getText().trim();
        String aadhar = aadharField.getText().trim();

        String senior = seniorYes.isSelected() ? "Yes" : "No";
        String existing = existingYes.isSelected() ? "Yes" : "No";

        Conn conn = new Conn();
        try {
            PreparedStatement ps = conn.prepare(
                "INSERT INTO signuptwo (formno, religion, category, income, education, occupation, pan, aadhar, seniorcitizen, existingaccount) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );
            ps.setString(1, formNumber);
            ps.setString(2, (String) religionBox.getSelectedItem());
            ps.setString(3, (String) categoryBox.getSelectedItem());
            ps.setString(4, (String) incomeBox.getSelectedItem());
            ps.setString(5, (String) educationBox.getSelectedItem());
            ps.setString(6, (String) occupationBox.getSelectedItem());
            ps.setString(7, pan);
            ps.setString(8, aadhar);
            ps.setString(9, senior);
            ps.setString(10, existing);
            ps.executeUpdate();

            setVisible(false);
            new SignupThree(formNumber).setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to save data. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            conn.close();
        }
    }

    public static void main(String[] args) {
        new SignupTwo("1234");
    }
}
