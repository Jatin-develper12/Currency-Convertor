package currency.convertor;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

class CurrencyConverter1 extends JFrame {
    private JComboBox<String> fromCurrency;
    private JComboBox<String> toCurrency;
    private JTextField amountField;
    private JLabel resultLabel;
    private JTextField updateRateField;
    private JComboBox<String> currencyToUpdate;
    private JLabel dateTimeLabel;
    private Map<String, Double> exchangeRates;
    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel(String imagePath) {
            backgroundImage = new ImageIcon(imagePath).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public CurrencyConverter1() {
        setTitle("Currency Converter");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        BackgroundPanel backgroundPanel = new BackgroundPanel("C:\\Users\\Jatin\\IdeaProjects\\" +
                "java_in_out.java\\src\\currency\\Photo/c1.png");
        backgroundPanel.setLayout(new GridLayout(8, 2));
        setContentPane(backgroundPanel);

        exchangeRates = new HashMap<>();
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("EUR", 0.85);
        exchangeRates.put("GBP", 0.74);
        exchangeRates.put("INR", 90.5);
        exchangeRates.put("JPY", 154.0);

        fromCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        toCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        amountField = new JTextField();
        resultLabel = new JLabel("Converted Amount: ");
        JButton convertButton = new JButton("Convert");
        JButton formulaButton = new JButton("Show Formula");

        convertButton.addActionListener(e -> convertCurrency());
        formulaButton.addActionListener(e -> showFormula());

        backgroundPanel.add(new JLabel("From: "));
        backgroundPanel.add(fromCurrency);
        backgroundPanel.add(new JLabel("To: "));
        backgroundPanel.add(toCurrency);
        backgroundPanel.add(new JLabel("Amount: "));
        backgroundPanel.add(amountField);
        backgroundPanel.add(convertButton);
        backgroundPanel.add(resultLabel);
        backgroundPanel.add(formulaButton);

        // Update Exchange Rate
        currencyToUpdate = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        updateRateField = new JTextField();
        JButton updateRateButton = new JButton("Update Rate");

        updateRateButton.addActionListener(e -> updateExchangeRate());

        backgroundPanel.add(new JLabel("Currency to Update: "));
        backgroundPanel.add(currencyToUpdate);
        backgroundPanel.add(new JLabel("New Rate: "));
        backgroundPanel.add(updateRateField);
        backgroundPanel.add(updateRateButton);

        // Date & Time Label
        dateTimeLabel = new JLabel();
        updateDateTime();
        backgroundPanel.add(new JLabel("Current Date & Time: "));
        backgroundPanel.add(dateTimeLabel);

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
            CurrencyConverter1 converter = new CurrencyConverter1();
            converter.setVisible(true);
        });
    }
}

