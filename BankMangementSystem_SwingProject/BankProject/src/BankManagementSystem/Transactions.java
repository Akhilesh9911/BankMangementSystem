package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener {

    JButton depositBtn, withdrawBtn, fastCashBtn, miniStatementBtn, pinChangeBtn, balanceBtn, exitBtn;
    String pin;

    static final int SX = 119, SY = 188, SW = 283, SH = 178;

    Transactions(String pin) {
        this.pin = pin;
        setTitle("ATM - Select Transaction");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(null);

        ImageIcon atmIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image scaled = atmIcon.getImage().getScaledInstance(700, 600, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(scaled));
        background.setLayout(null);
        background.setBounds(0, 0, 700, 600);
        add(background);

        JLabel heading = new JLabel("Select Transaction", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 14));
        heading.setForeground(Color.WHITE);
        heading.setBounds(SX, SY + 6, SW, 20);
        background.add(heading);

        // 2-column grid of buttons inside screen: 6 options + exit centered
        int btnW = 128, btnH = 24, gapX = 7, gapY = 5;
        int col1X = SX + 8;
        int col2X = SX + 8 + btnW + gapX;
        int startBtnY = SY + 32;

        depositBtn     = makeBtn("Deposit",        col1X, startBtnY);
        withdrawBtn    = makeBtn("Withdrawal",     col2X, startBtnY);
        fastCashBtn    = makeBtn("Fast Cash",      col1X, startBtnY + (btnH + gapY));
        miniStatementBtn = makeBtn("Mini Statement", col2X, startBtnY + (btnH + gapY));
        pinChangeBtn   = makeBtn("Change PIN",     col1X, startBtnY + (btnH + gapY) * 2);
        balanceBtn     = makeBtn("Balance",        col2X, startBtnY + (btnH + gapY) * 2);
        exitBtn        = makeBtn("Exit",           col1X + (btnW + gapX) / 2, startBtnY + (btnH + gapY) * 3);

        background.add(depositBtn);
        background.add(withdrawBtn);
        background.add(fastCashBtn);
        background.add(miniStatementBtn);
        background.add(pinChangeBtn);
        background.add(balanceBtn);
        background.add(exitBtn);

        for (JButton b : new JButton[]{depositBtn, withdrawBtn, fastCashBtn, miniStatementBtn, pinChangeBtn, balanceBtn}) {
            b.setPreferredSize(new Dimension(btnW, btnH));
            b.setSize(btnW, btnH);
        }
        exitBtn.setSize(btnW, btnH);

        setSize(700, 600);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setVisible(true);
    }

    private JButton makeBtn(String text, int x, int y) {
        int btnW = 128, btnH = 24;
        JButton btn = new JButton(text);
        btn.setBounds(x, y, btnW, btnH);
        btn.setFont(new Font("SansSerif", Font.BOLD, 11));
        btn.setBackground(new Color(37, 99, 235));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);
        return btn;
    }

    public void actionPerformed(ActionEvent ae) {
        Object src = ae.getSource();
        if (src == exitBtn) {
            int c = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Exit", JOptionPane.YES_NO_OPTION);
            if (c == JOptionPane.YES_OPTION) System.exit(0);
        } else if (src == depositBtn) {
            setVisible(false); new Deposit(pin).setVisible(true);
        } else if (src == withdrawBtn) {
            setVisible(false); new Withdrawal(pin).setVisible(true);
        } else if (src == fastCashBtn) {
            setVisible(false); new FastCash(pin).setVisible(true);
        } else if (src == miniStatementBtn) {
            new MiniStatement(pin).setVisible(true);
        } else if (src == pinChangeBtn) {
            setVisible(false); new PinChange(pin).setVisible(true);
        } else if (src == balanceBtn) {
            setVisible(false); new BalanceEnquiry(pin).setVisible(true);
        }
    }

    public static void main(String[] args) { new Transactions("1234"); }
}
