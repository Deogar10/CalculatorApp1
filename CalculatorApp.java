import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends JFrame implements ActionListener {

    private JTextField display;
    private String operand1 = "";
    private String operator = "";
    private boolean startNewNumber = true;

    public CalculatorApp() {
        setTitle("Calculator App");
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C"
        };

        for (String b : buttons) {
            JButton button = new JButton(b);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);
            panel.add(button);
            if (b.equals("C")) {
                // Span the clear button across the grid bottom
                panel.add(new JLabel()); // to fill one cell
                panel.add(new JLabel()); // to fill one cell
                panel.add(new JLabel()); // to fill one cell
            }
        }

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if ("0123456789.".contains(command)) {
            if (startNewNumber) {
                display.setText(command.equals(".") ? "0." : command);
                startNewNumber = false;
            } else {
                if (!(command.equals(".") && display.getText().contains("."))) {
                    display.setText(display.getText() + command);
                }
            }
        } else if ("+-*/".contains(command)) {
            if (!operator.isEmpty()) {
                calculate();
            }
            operand1 = display.getText();
            operator = command;
            startNewNumber = true;
        } else if ("=".equals(command)) {
            if (!operator.isEmpty()) {
                calculate();
                operator = "";
            }
            startNewNumber = true;
        } else if ("C".equals(command)) {
            display.setText("0");
            operand1 = "";
            operator = "";
            startNewNumber = true;
        }
    }

    private void calculate() {
        double result = 0;
        double num1 = Double.parseDouble(operand1);
        double num2 = Double.parseDouble(display.getText());

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    display.setText("0");
                    operand1 = "";
                    operator = "";
                    startNewNumber = true;
                    return;
                } else {
                    result = num1 / num2;
                }
                break;
        }
        display.setText(Double.toString(result));
        operand1 = Double.toString(result);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorApp());
    }
}