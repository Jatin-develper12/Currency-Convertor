package currency.convertor;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

class CurrencyConverter extends JFrame {
    private JComboBox<String> fromCurrency;
    private JComboBox<String> toCurrency;
    private JTextField amountField;
    private JLabel resultLabel;
    private JTextField updateRateField;
    private JComboBox<String> currencyToUpdate;
    private JLabel dateTimeLabel;
    private Map<String, Double> exchangeRates;

    public CurrencyConverter() {
        JLabel lebel1;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/currencyPhoto.png"));
        System.out.println(getClass().getClassLoader().getResource("icons/currencyPhoto.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350,10,100,100);
        add(image);


        lebel1 = new JLabel("Welcome to ATM");
        lebel1.setForeground(Color.YELLOW);
        lebel1.setFont(new Font("AvantGarde", Font.BOLD,38));
        lebel1.setBounds(250,125,450,40);
        add(lebel1);


        setTitle("Currency Converter");
        setSize(400, 350); // Increased height to accommodate date & time
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 2)); // Adjusted for new row

        exchangeRates = new HashMap<>();
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("EUR", 0.93);
        exchangeRates.put("GBP", 0.78);
        exchangeRates.put("INR", 85.56);
        exchangeRates.put("JPY", 150.27);

        fromCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        toCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        amountField = new JTextField();
        resultLabel = new JLabel("Converted Amount: ");
        JButton convertButton = new JButton("Convert");
        JButton formulaButton = new JButton("Show Formula");

        convertButton.addActionListener(e -> convertCurrency());
        formulaButton.addActionListener(e -> showFormula());

        add(new JLabel("From: "));
        add(fromCurrency);
        add(new JLabel("To: "));
        add(toCurrency);
        add(new JLabel("Amount: "));
        add(amountField);
        add(convertButton);
        add(resultLabel);
        add(formulaButton);

        // Update Exchange Rate
        currencyToUpdate = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        updateRateField = new JTextField();
        JButton updateRateButton = new JButton("Update Rate");

        updateRateButton.addActionListener(e -> updateExchangeRate());

        add(new JLabel("Currency to Update: "));
        add(currencyToUpdate);
        add(new JLabel("New Rate: "));
        add(updateRateField);
        add(updateRateButton);

        // Date & Time Label
        dateTimeLabel = new JLabel();
        updateDateTime(); // Initial update
        add(new JLabel("Current Date & Time: "));
        add(dateTimeLabel);

        // Timer to update time every second
        Timer timer = new Timer(1000, (ActionEvent e) -> updateDateTime());
        timer.start();
    }

    private void convertCurrency() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String from = (String) fromCurrency.getSelectedItem();
            String to = (String) toCurrency.getSelectedItem();

            if (from != null && to != null) {
                double convertedAmount = amount * (exchangeRates.get(to) / exchangeRates.get(from));
                resultLabel.setText("Converted Amount: " + String.format("%.2f", convertedAmount) + " " + to);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateExchangeRate() {
        try {
            String currency = (String) currencyToUpdate.getSelectedItem();
            double newRate = Double.parseDouble(updateRateField.getText());

            if (currency != null && newRate > 0) {
                exchangeRates.put(currency, newRate);
                JOptionPane.showMessageDialog(this, "Exchange rate updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid exchange rate", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showFormula() {
        String from = (String) fromCurrency.getSelectedItem();
        String to = (String) toCurrency.getSelectedItem();
        if (from != null && to != null) {
            String formula = "Formula: Amount × (" + to + " rate / " + from + " rate)";
            JOptionPane.showMessageDialog(this, formula, "Exchange Formula", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void updateDateTime() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        dateTimeLabel.setText(formatter.format(new Date()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CurrencyConverter converter = new CurrencyConverter();
            converter.setVisible(true);
        });
    }
}
