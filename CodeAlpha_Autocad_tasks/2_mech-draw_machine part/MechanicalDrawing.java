import javax.swing.*;
import java.awt.*;

public class MechanicalDrawing extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setStroke(new BasicStroke(2));

        // Front View
        g2.drawOval(50, 50, 120, 120);
        g2.drawString("Front View", 70, 190);

        // Top View
        g2.drawRect(220, 70, 140, 60);
        g2.drawString("Top View", 250, 150);

        // Side View
        g2.drawRect(220, 180, 60, 120);
        g2.drawString("Side View", 220, 320);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Mechanical Drawing");
        frame.add(new MechanicalDrawing());
        frame.setSize(450, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
