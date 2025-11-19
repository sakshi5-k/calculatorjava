import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StylishCalculatorFull extends JFrame implements ActionListener {

    JTextField display;
    double num1 = 0, num2 = 0, result = 0;
    char operator;

    // Custom colors
    Color bgColor = new Color(30, 30, 30);
    Color btnColor = new Color(50, 50, 50);
    Color opColor = new Color(70, 0, 90);
    Color equalColor = new Color(0, 100, 200);
    Color hoverColor = new Color(100, 100, 100);

    StylishCalculatorFull() {

        // Title on window
        setTitle("CALCULATOR");

        // Make full screen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Background
        getContentPane().setBackground(bgColor);
        setLayout(new BorderLayout());

        // ---------- TITLE LABEL IN THE MIDDLE ----------
        JLabel title = new JLabel("CALCULATOR", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 50));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // ---------- CENTER PANEL TO HOLD CALCULATOR ----------
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.setOpaque(false); // transparent so background shows

        // Display field
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 60));
        display.setEditable(false);
        display.setBackground(new Color(10, 10, 10));
        display.setForeground(Color.WHITE);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        centerPanel.add(display, BorderLayout.NORTH);

        // Button grid
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 20, 20));
        buttonPanel.setBackground(bgColor);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 300, 40, 300)); 
        // ↑ Padding (300 px left & right) will center calculator on screen

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "C", "+",
            "="
        };

        for (String text : buttons) {
            buttonPanel.add(createButton(text));
        }

        centerPanel.add(buttonPanel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Create stylish button
    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 40));
        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder());

        if (text.matches("[0-9.]")) btn.setBackground(btnColor);
        else if (text.equals("=")) btn.setBackground(equalColor);
        else btn.setBackground(opColor);

        // Hover animation
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hoverColor);
            }
            public void mouseExited(MouseEvent e) {
                if (text.matches("[0-9.]")) btn.setBackground(btnColor);
                else if (text.equals("=")) btn.setBackground(equalColor);
                else btn.setBackground(opColor);
            }
        });

        btn.addActionListener(this);
        return btn;
    }

    // Handle button actions
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("[0-9.]")) {
            display.setText(display.getText() + command);
        }
        else if (command.equals("C")) {
            display.setText("");
        }
        else if (command.equals("=")) {

            try {
                num2 = Double.parseDouble(display.getText());

                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/':
                        if (num2 == 0) {
                            display.setText("Error");
                            return;
                        }
                        result = num1 / num2;
                        break;
                }

                display.setText(String.valueOf(result));

            } catch (Exception ex) {
                display.setText("Error");
            }
        }
        else {
            try {
                num1 = Double.parseDouble(display.getText());
                operator = command.charAt(0);
                display.setText("");
            } catch (Exception ex) {
                display.setText("Error");
            }
        }
    }

    public static void main(String[] args) {
        new StylishCalculatorFull();
    }
}
