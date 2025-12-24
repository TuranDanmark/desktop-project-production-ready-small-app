package main.java.ui;

import main.java.logic.Calculator;
import main.java.logic.Operation;
import java.math.BigDecimal;

import javax.swing.*;
import java.awt.*;

public class CalculatorUI {

    private final Calculator calculator = new Calculator();
    private final JTextField display = new JTextField();

    public CalculatorUI() {
        JFrame frame = new JFrame("Calculator");

        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);

        JPanel buttonsPanel = new JPanel(new GridLayout(4, 4, 10, 10));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.addActionListener(e -> onButtonClick(text));
            buttonsPanel.add(button);
        }

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(display, BorderLayout.NORTH);
        frame.add(buttonsPanel, BorderLayout.CENTER);

        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void onButtonClick(String text) {
        try {
            if (text.matches("[0-9]")) {
                display.setText(display.getText() + text);
            } else if (text.matches("[+\\-*/]")) {
                calculator.calculate(new BigDecimal(display.getText()));

                switch (text) {
                    case "+" -> calculator.setOperation(Operation.ADD);
                    case "-" -> calculator.setOperation(Operation.SUBTRACT);
                    case "*" -> calculator.setOperation(Operation.MULTIPLY);
                    case "/" -> calculator.setOperation(Operation.DIVIDE);
                }

                display.setText("");
            } else if ("=".equals(text)) {
                calculator.calculate(new BigDecimal(display.getText()));
                display.setText(calculator.getResult().toString());
            } else if ("C".equals(text)) {
                calculator.clear();
                display.setText("");
            }
        } catch (Exception ex) {
            display.setText("Error");
        }
    }
}
