import java.awt.*;
import java.awt.event.*;

public class Myshape extends Frame implements ActionListener {

    Button cancelBtn;

    public Myshape() {
        // ----- Frame setup -----
        setTitle("My shapes");
        setSize(400, 400);
        setLayout(null);
        setBackground(Color.WHITE);

        // ----- Title Label -----
        Label title = new Label("My shapes", Label.LEFT);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBounds(20, 40, 200, 30);
        add(title);

        // ----- Cancel Button (X) -----
        cancelBtn = new Button("X");
        cancelBtn.setBounds(340, 40, 40, 30);
        cancelBtn.setBackground(Color.blue);
        cancelBtn.setForeground(Color.white);
        cancelBtn.setFont(new Font("Dialog", Font.BOLD, 16));
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        // ----- Window closing -----
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    // ----- Paint Method -----
    public void paint(Graphics g) {
        // Face outline
        g.setColor(new Color(180, 100, 0)); // brown-orange
        g.drawOval(120, 120, 150, 150);

        // Eyes
        g.fillOval(160, 170, 20, 20);
        g.fillOval(210, 170, 20, 20);

        // Smile
        g.drawArc(160, 180, 70, 60, 180, 180);
    }

    // ----- Button Action -----
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cancelBtn) {
            dispose(); // Close the window
        }
    }

    // ----- Main Method -----
    public static void main(String[] args) {
        new Myshape();
    }
}
