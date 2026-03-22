import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class BankAccount {
    private double balance = 0;
    private int pin = 1234;
    private ArrayList<String> history = new ArrayList<>();

    public boolean login(int enteredPin) {
        return enteredPin == pin;
    }

    public void changePin(int oldPin, int newPin) {
        if (oldPin == pin) {
            pin = newPin;
            history.add("PIN changed successfully");
        }
    }

    public void deposit(double amt) {
        if (amt > 0) {
            balance += amt;
            history.add("Deposited: " + amt);
        }
    }

    public boolean withdraw(double amt) {
        if (amt > balance || amt <= 0) return false;
        balance -= amt;
        history.add("Withdrawn: " + amt);
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public String getHistory() {
        StringBuilder h = new StringBuilder();
        for (String s : history) {
            h.append(s).append("\n");
        }
        return h.toString();
    }
}

public class BankingProGUI extends JFrame implements ActionListener {

    BankAccount acc = new BankAccount();

    JTextField pinField, amountField, newPinField;
    JTextArea output;
    JButton loginBtn, depositBtn, withdrawBtn, balanceBtn, changePinBtn, historyBtn;

    boolean loggedIn = false;

    BankingProGUI() {
        setTitle("💳 Banking Pro App");
        setSize(400, 500);
        setLayout(new FlowLayout());
        getContentPane().setBackground(new Color(30, 30, 30));

        JLabel pinLabel = new JLabel("Enter PIN:");
        pinLabel.setForeground(Color.WHITE);
        add(pinLabel);

        pinField = new JTextField(10);
        add(pinField);

        loginBtn = new JButton("Login");
        add(loginBtn);

        output = new JTextArea(10, 30);
        output.setEditable(false);
        output.setBackground(Color.BLACK);
        output.setForeground(Color.GREEN);
        add(output);

        JLabel amtLabel = new JLabel("Enter Amount:");
        amtLabel.setForeground(Color.WHITE);
        add(amtLabel);

        amountField = new JTextField(10);
        add(amountField);

        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");
        balanceBtn = new JButton("Balance");

        add(depositBtn);
        add(withdrawBtn);
        add(balanceBtn);

        JLabel newPinLabel = new JLabel("New PIN:");
        newPinLabel.setForeground(Color.WHITE);
        add(newPinLabel);

        newPinField = new JTextField(10);
        add(newPinField);

        changePinBtn = new JButton("Change PIN");
        historyBtn = new JButton("History");

        add(changePinBtn);
        add(historyBtn);

        // actions
        loginBtn.addActionListener(this);
        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);
        balanceBtn.addActionListener(this);
        changePinBtn.addActionListener(this);
        historyBtn.addActionListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == loginBtn) {
            int pin = Integer.parseInt(pinField.getText());
            if (acc.login(pin)) {
                loggedIn = true;
                output.setText("✅ Login Successful\n");
            } else {
                output.setText("❌ Wrong PIN\n");
            }
            return;
        }

        if (!loggedIn) {
            output.setText("⚠️ Please login first");
            return;
        }

        double amt = 0;
        try {
            amt = Double.parseDouble(amountField.getText());
        } catch (Exception ex) {}

        if (e.getSource() == depositBtn) {
            acc.deposit(amt);
            output.setText("💰 Deposited: " + amt);
        }

        if (e.getSource() == withdrawBtn) {
            if (acc.withdraw(amt)) {
                output.setText("💸 Withdrawn: " + amt);
            } else {output.setText("Insufficient Balance");
            }
        }

        if (e.getSource() == balanceBtn) {
            output.setText(" Balance: " + acc.getBalance());
        }

        if (e.getSource() == changePinBtn) {
            int oldPin = Integer.parseInt(pinField.getText());
            int newPin = Integer.parseInt(newPinField.getText());
            acc.changePin(oldPin, newPin);
            output.setText("PIN Updated");
        }

        if (e.getSource() == historyBtn) {
            output.setText("Transaction History:\n" + acc.getHistory());
        }
    }

    public static void main(String[] args) {
        new BankingProGUI();
    }
}