import java.awt.*;
import java.awt.event.*;

public class Multiplicationtable extends Frame implements ActionListener {
    // Declare AWT components
    Label lblTitle, lblNumber, lblResult;
    TextField txtNumber;
    TextArea txtOutput;
    Button btnDisplay, btnClear;

    public Multiplicationtable() {
        // Frame settings
        setTitle("MultiplicationProject_REG2142"); // 🔹 Replace REG2142 with your registration number
        setSize(400, 400);
        setLayout(null);
        setBackground(new Color(240, 248, 255)); // Light blue background
        setLocation(500, 250);

        // Create components
        lblTitle = new Label("MULTIPLICATION TABLE GENERATOR");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitle.setBounds(60, 50, 280, 25);

        lblNumber = new Label("Enter a Number:");
        lblNumber.setBounds(50, 100, 100, 25);

        txtNumber = new TextField();
        txtNumber.setBounds(160, 100, 100, 25);

        btnDisplay = new Button("Display");
        btnDisplay.setBounds(280, 100, 70, 25);

        lblResult = new Label("Result:");
        lblResult.setBounds(50, 140, 50, 25);

        txtOutput = new TextArea();
        txtOutput.setEditable(false);
        txtOutput.setBounds(50, 170, 300, 150);

        btnClear = new Button("Clear");
        btnClear.setBounds(160, 330, 70, 25);

        // Add components to Frame
        add(lblTitle);
        add(lblNumber);
        add(txtNumber);
        add(btnDisplay);
        add(lblResult);
        add(txtOutput);
        add(btnClear);

        // Add action listeners
        btnDisplay.addActionListener(this);
        btnClear.addActionListener(this);

        // Close window event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    // Handle button clicks
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnDisplay) {
            try {
                int num = Integer.parseInt(txtNumber.getText());
                StringBuilder table = new StringBuilder();

                for (int i = 1; i <= 10; i++) {
                    table.append(num).append(" x ").append(i)
                            .append(" = ").append(num * i).append("\n");
                }

                txtOutput.setText(table.toString());
            } catch (NumberFormatException ex) {
                txtOutput.setText("⚠️ Please enter a valid number!");
            }
        } else if (e.getSource() == btnClear) {
            txtNumber.setText("");
            txtOutput.setText("");
            txtNumber.requestFocus();
        }
    }

    // Main method
    public static void main(String[] args) {
        new Multiplicationtable();
    }
}
