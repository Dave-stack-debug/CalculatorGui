import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public final class CalculatorGUI extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final JTextField display;
    private final JButton[] digitButtons = new JButton[10];
    private final JButton decimalButton;
    private final JButton addButton;
    private final JButton subButton;
    private final JButton mulButton;
    private final JButton divButton;
    private final JButton equalsButton;
    private final JButton clearButton;

    private double currentTotal = 0;
    private String currentOperator = "";
    private boolean startNewNumber = true;
    private boolean errorState = false;

    public CalculatorGUI() {
        super("Simple Calculator");
        setSize(320, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        display = new JTextField("0");
        display.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));

        clearButton = new JButton("C");
        divButton = new JButton("/");
        mulButton = new JButton("*");
        subButton = new JButton("-");
        addButton = new JButton("+");
        equalsButton = new JButton("=");
        decimalButton = new JButton(".");

        for (int i = 0; i < 10; i++) {
            digitButtons[i] = new JButton(String.valueOf(i));
        }

        buttonPanel.add(clearButton);
        buttonPanel.add(new JLabel());
        buttonPanel.add(new JLabel());
        buttonPanel.add(divButton);

        buttonPanel.add(digitButtons[7]);
        buttonPanel.add(digitButtons[8]);
        buttonPanel.add(digitButtons[9]);
        buttonPanel.add(mulButton);

        buttonPanel.add(digitButtons[4]);
        buttonPanel.add(digitButtons[5]);
        buttonPanel.add(digitButtons[6]);
        buttonPanel.add(subButton);

        buttonPanel.add(digitButtons[1]);
        buttonPanel.add(digitButtons[2]);
        buttonPanel.add(digitButtons[3]);
        buttonPanel.add(addButton);

        buttonPanel.add(digitButtons[0]);
        buttonPanel.add(decimalButton);
        buttonPanel.add(equalsButton);
        buttonPanel.add(new JLabel());

        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        initListeners();
    }

    private void initListeners() {
        for (JButton digitButton : digitButtons) {
            digitButton.addActionListener(this);
        }

        decimalButton.addActionListener(this);
        addButton.addActionListener(this);
        subButton.addActionListener(this);
        mulButton.addActionListener(this);
        divButton.addActionListener(this);
        equalsButton.addActionListener(this);
        clearButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (errorState) {
            resetCalculator();
        }

        Object source = e.getSource();

        if (source == clearButton) {
            resetCalculator();
            return;
        }

        if (source == decimalButton) {
            appendDecimal();
            return;
        }

        if (source == addButton || source == subButton || source == mulButton || source == divButton) {
            handleOperator(((JButton) source).getText());
            return;
        }

        if (source == equalsButton) {
            computeResult();
            currentOperator = "";
            startNewNumber = true;
            return;
        }

        for (int i = 0; i < digitButtons.length; i++) {
            if (source == digitButtons[i]) {
                appendDigit(i);
                return;
            }
        }
    }

    private void appendDigit(int digit) {
        if (startNewNumber || "0".equals(display.getText())) {
            display.setText(String.valueOf(digit));
        } else {
            display.setText(display.getText() + digit);
        }
        startNewNumber = false;
    }

    private void appendDecimal() {
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
            return;
        }
        if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    private void handleOperator(String operator) {
        if (!currentOperator.isEmpty() && !startNewNumber) {
            computeResult();
        } else {
            currentTotal = parseDisplayValue();
        }
        currentOperator = operator;
        startNewNumber = true;
    }

    private void computeResult() {
        try {
            double currentValue = parseDisplayValue();
            switch (currentOperator) {
                case "+":
                    currentTotal += currentValue;
                    break;
                case "-":
                    currentTotal -= currentValue;
                    break;
                case "*":
                    currentTotal *= currentValue;
                    break;
                case "/":
                    if (currentValue == 0) {
                        display.setText("Error");
                        errorState = true;
                        return;
                    }
                    currentTotal /= currentValue;
                    break;
                default:
                    currentTotal = currentValue;
                    break;
            }
            display.setText(formatNumber(currentTotal));
            startNewNumber = true;
        } catch (NumberFormatException ex) {
            display.setText("Error");
            errorState = true;
        }
    }

    private double parseDisplayValue() {
        return Double.parseDouble(display.getText());
    }

    private String formatNumber(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    private void resetCalculator() {
        currentTotal = 0;
        currentOperator = "";
        startNewNumber = true;
        errorState = false;
        display.setText("0");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorGUI gui = new CalculatorGUI();
            gui.setVisible(true);
        });
    }
}
