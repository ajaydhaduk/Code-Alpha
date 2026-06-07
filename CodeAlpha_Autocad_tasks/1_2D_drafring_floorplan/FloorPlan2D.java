import javax.swing.*;
import java.awt.*;

public class FloorPlan2D extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setStroke(new BasicStroke(4)); // wall thickness

        // Living Room
        g2.drawRect(50, 50, 200, 150);
        g2.drawString("Living Room", 110, 130);

        // Bedroom
        g2.drawRect(260, 50, 180, 150);
        g2.drawString("Bedroom", 320, 130);

        // Kitchen
        g2.drawRect(50, 210, 160, 120);
        g2.drawString("Kitchen", 90, 270);

        // Bathroom
        g2.drawRect(220, 210, 100, 120);
        g2.drawString("Bathroom", 235, 270);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("2D Floor Plan");
        frame.add(new FloorPlan2D());
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
