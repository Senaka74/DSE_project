package DSE132;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.border.LineBorder;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.JOptionPane;

public class Currency_Converter extends JFrame {

    private JPanel contentPane;
    private JTextField txtAmount;
    private JTextField txtResult;

    // 1
    double usd = 307.0;
    double eur = 356.0;
    double gbp = 380.0;
    double aud = 200.0;
    double cad = 219.0;
    double chf = 382.0;
    double cny = 43.0;
    double nzd = 175.0;
    double inr = 3.5;
    double jpy = 2.0;
    double lkr = 1.0;

    // 2
    String[] currencyNames = {
            "",
            "USD - US Dollar",
            "EUR - Euro",
            "GBP - British Pound",
            "JPY - Japanese Yen",
            "AUD - Australian Dollar",
            "CAD - Canadian Dollar",
            "CHF - Swiss Franc",
            "CNY - Chinese Yuan",
            "NZD - New Zealand Dollar",
            "INR - Indian Rupee",
            "LKR - Sri Lankan Rupee"
    };

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Currency_Converter frame = new Currency_Converter();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Currency_Converter() {

        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 317);

        // 3
        contentPane = new JPanel();
        contentPane.setBackground(new Color(77, 158, 245));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // 4
        JPanel header = new JPanel();
        header.setBackground(new Color(24, 175, 245));
        header.setBounds(0, 0, 434, 54);
        contentPane.add(header);
        header.setLayout(null);

        // 5
        JLabel lblTitle = new JLabel("CURRENCY CONVERTER");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Cambria", Font.BOLD, 37));
        lblTitle.setBounds(10, 11, 400, 38);
        header.add(lblTitle);

        // 6
        JPanel panel = new JPanel();
        panel.setBackground(new Color(141, 234, 250));
        panel.setBorder(new LineBorder(new Color(141, 234, 250), 3));
        panel.setBounds(10, 52, 414, 144);
        contentPane.add(panel);
        panel.setLayout(null);

        // 7
        JComboBox<String> comboFrom = new JComboBox<>(currencyNames);
        comboFrom.setForeground(Color.GRAY);
        comboFrom.setBackground(new Color(196, 244, 255));
        comboFrom.setFont(new Font("Calibri", Font.BOLD, 16));
        comboFrom.setBounds(10, 43, 145, 33);
        panel.add(comboFrom);

        // 8
        JComboBox<String> comboTo = new JComboBox<>(currencyNames);
        comboTo.setForeground(Color.GRAY);
        comboTo.setBackground(new Color(196, 244, 255));
        comboTo.setFont(new Font("Calibri", Font.BOLD, 16));
        comboTo.setBounds(259, 43, 145, 33);
        panel.add(comboTo);

        // 9
        txtAmount = new JTextField();
        txtAmount.setBackground(new Color(225, 250, 253));
        txtAmount.setFont(new Font("Calibri", Font.BOLD, 16));
        txtAmount.setHorizontalAlignment(SwingConstants.RIGHT);
        txtAmount.setBounds(10, 87, 145, 33);
        panel.add(txtAmount);

        // 10
        txtResult = new JTextField();
        txtResult.setBackground(new Color(225, 250, 253));
        txtResult.setFont(new Font("Calibri", Font.BOLD, 16));
        txtResult.setHorizontalAlignment(SwingConstants.RIGHT);
        txtResult.setBounds(259, 87, 145, 33);
        panel.add(txtResult);

        //11
        JLabel lblFrom = new JLabel("  FROM");
        lblFrom.setForeground(new Color(32, 133, 255));
        lblFrom.setBackground(new Color(32, 133, 255));
        lblFrom.setFont(new Font("Cambria", Font.BOLD, 20));
        lblFrom.setBounds(43, 16, 85, 29);
        panel.add(lblFrom);

        // 12
        JLabel lblTo = new JLabel("    TO");
        lblTo.setForeground(new Color(32, 133, 255));
        lblTo.setBackground(new Color(32, 133, 255));
        lblTo.setFont(new Font("Cambria", Font.BOLD, 20));
        lblTo.setBounds(299, 16, 85, 29);
        panel.add(lblTo);

        // 13
        JButton btnConvert = new JButton("CONVERT");
        btnConvert.setForeground(new Color(255, 255, 255));
        btnConvert.setBackground(new Color(10, 182, 211));
        btnConvert.setFont(new Font("Arial", Font.BOLD, 14));
        btnConvert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String from = comboFrom.getSelectedItem().toString();
                String to = comboTo.getSelectedItem().toString();

                if (from.equals("") || to.equals("")) {
                    JOptionPane.showMessageDialog(contentPane, "Please select both currencies.");
                    return;
                }

                double amount = Double.parseDouble(txtAmount.getText());

                double result = convert(amount, from, to);

                txtResult.setText(String.format("%.2f", result));
            }
        });
        btnConvert.setBounds(10, 230, 105, 35);
        contentPane.add(btnConvert);

        // 14
        JButton btnReset = new JButton("RESET");
        btnReset.setForeground(new Color(255, 255, 255));
        btnReset.setBackground(new Color(10, 182, 211));
        btnReset.setFont(new Font("Arial", Font.BOLD, 14));
        btnReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtAmount.setText("");
                txtResult.setText("");
                comboFrom.setSelectedIndex(0);
                comboTo.setSelectedIndex(0);
                txtAmount.requestFocus();
            }
        });
        btnReset.setBounds(159, 230, 105, 35);
        contentPane.add(btnReset);

        // 15
        JButton btnExit = new JButton("EXIT");
        btnExit.setForeground(new Color(255, 255, 255));
        btnExit.setBackground(new Color(10, 182, 211));
        btnExit.setFont(new Font("Arial", Font.BOLD, 14));
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int answer = JOptionPane.showConfirmDialog(
                        contentPane,
                        "Are you sure you want to exit?",
                        "Exit",
                        JOptionPane.YES_NO_OPTION
                );

                if (answer == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        btnExit.setBounds(320, 230, 105, 35);
        contentPane.add(btnExit);
    }

    // 16
    public double convert(double amount, String from, String to) {

        double fromRate = getRate(from);
        double toRate = getRate(to);

        // 17
        double inLKR = amount * fromRate;
        return inLKR / toRate;
    }

    // 18
    public double getRate(String name) {

        if (name.startsWith("USD")) return usd;
        if (name.startsWith("EUR")) return eur;
        if (name.startsWith("GBP")) return gbp;
        if (name.startsWith("AUD")) return aud;
        if (name.startsWith("CAD")) return cad;
        if (name.startsWith("CHF")) return chf;
        if (name.startsWith("CNY")) return cny;
        if (name.startsWith("NZD")) return nzd;
        if (name.startsWith("INR")) return inr;
        if (name.startsWith("JPY")) return jpy;
        return lkr;   
    }
}
