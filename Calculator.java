import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;
    private boolean startNewNumber = true;
    
    public Calculator() {
        // Set up the window
        setTitle("Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(45, 45, 45));
        
        // Create display
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 32));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(new Color(60, 60, 60));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        display.setText("0");
        add(display, BorderLayout.NORTH);
        
        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(new Color(45, 45, 45));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Button labels
        String[] buttons = {
            "C", "⌫", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "±", "0", ".", "="
        };
        
        // Create and add buttons
        for (String text : buttons) {
            JButton button = createButton(text);
            buttonPanel.add(button);
        }
        
        add(buttonPanel, BorderLayout.CENTER);
        
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 24));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.addActionListener(this);
        
        // Color scheme
        if (text.matches("[0-9.]")) {
            // Number buttons - dark gray
            button.setBackground(new Color(80, 80, 80));
            button.setForeground(Color.WHITE);
        } else if (text.equals("=")) {
            // Equals button - blue
            button.setBackground(new Color(0, 122, 255));
            button.setForeground(Color.WHITE);
        } else if (text.matches("[+\\-×÷%]")) {
            // Operator buttons - orange
            button.setBackground(new Color(255, 149, 0));
            button.setForeground(Color.WHITE);
        } else {
            // Function buttons - lighter gray
            button.setBackground(new Color(100, 100, 100));
            button.setForeground(Color.WHITE);
        }
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            Color original = button.getBackground();
            public void mouseEntered(MouseEvent e) {
                button.setBackground(original.brighter());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(original);
            }
        });
        
        return button;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        // Number buttons
        if (command.matches("[0-9]")) {
            if (startNewNumber) {
                currentInput = command;
                startNewNumber = false;
            } else {
                currentInput += command;
            }
            display.setText(currentInput);
        }
        // Decimal point
        else if (command.equals(".")) {
            if (startNewNumber) {
                currentInput = "0.";
                startNewNumber = false;
            } else if (!currentInput.contains(".")) {
                currentInput += ".";
            }
            display.setText(currentInput);
        }
        // Clear
        else if (command.equals("C")) {
            currentInput = "";
            operator = "";
            firstNumber = 0;
            startNewNumber = true;
            display.setText("0");
        }
        // Backspace
        else if (command.equals("⌫")) {
            if (currentInput.length() > 0) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                display.setText(currentInput.isEmpty() ? "0" : currentInput);
            }
        }
        // Plus/Minus toggle
        else if (command.equals("±")) {
            if (!currentInput.isEmpty() && !currentInput.equals("0")) {
                if (currentInput.startsWith("-")) {
                    currentInput = currentInput.substring(1);
                } else {
                    currentInput = "-" + currentInput;
                }
                display.setText(currentInput);
            }
        }
        // Operators
        else if (command.matches("[+\\-×÷%]")) {
            if (!currentInput.isEmpty()) {
                if (!operator.isEmpty()) {
                    calculateResult();
                } else {
                    firstNumber = Double.parseDouble(currentInput);
                }
                operator = command;
                startNewNumber = true;
            }
        }
        // Equals
        else if (command.equals("=")) {
            if (!operator.isEmpty() && !currentInput.isEmpty()) {
                calculateResult();
                operator = "";
            }
        }
    }
    
    private void calculateResult() {
        double secondNumber = Double.parseDouble(currentInput);
        double result = 0;
        
        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "×":
                result = firstNumber * secondNumber;
                break;
            case "÷":
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                } else {
                    display.setText("Error");
                    currentInput = "";
                    operator = "";
                    firstNumber = 0;
                    startNewNumber = true;
                    return;
                }
                break;
            case "%":
                result = firstNumber % secondNumber;
                break;
        }
        
        // Format result
        if (result == (long) result) {
            currentInput = String.valueOf((long) result);
        } else {
            currentInput = String.valueOf(result);
        }
        
        display.setText(currentInput);
        firstNumber = result;
        startNewNumber = true;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}