import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.Random;

public class Java2DArtWork extends JFrame {

    public Java2DArtWork() {
        setTitle("Java 2D Advanced Topic - Extra Credit Art");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new ArtCanvas());
    }

    public static void main(String[] args) {
        // Run the GUI safely
        SwingUtilities.invokeLater(() -> {
            new Java2DArtWork().setVisible(true);
        });
    }
}

class ArtCanvas extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        int width = getWidth();
        int height = getHeight();

        g2d.setColor(new Color(15, 15, 30));
        g2d.fill(new Rectangle2D.Double(0, 0, width, height));

        // Translate the 0,0 origin to the exact center of the screen
        g2d.translate(width / 2.0, height / 2.0);

        Random rnd = new Random();
        int numPetals = 72; // Loops 72 times to create a dense, complex pattern

        for (int i = 0; i < numPetals; i++) {
            // Rotate the canvas slightly for each iteration
            g2d.rotate(2 * Math.PI / numPetals);

            // Generate a random, solid color
            Color randomColor = new Color(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
            g2d.setColor(randomColor);
            g2d.setStroke(new BasicStroke(2.0f));

            g2d.draw(new Line2D.Double(0, 0, 400, 0));

            g2d.draw(new QuadCurve2D.Double(0, 0, 200, 200, 400, 0));

            g2d.setColor(new Color(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256)));
            g2d.draw(new CubicCurve2D.Double(150, 0, 250, -300, 450, 300, 600, 0));

            g2d.fill(new RoundRectangle2D.Double(200, -10, 20, 20, 10, 10));

            g2d.fill(new Ellipse2D.Double(380, -20, 40, 40));

            g2d.setColor(Color.WHITE);
            g2d.draw(new Arc2D.Double(450, -75, 150, 150, 45, 180, Arc2D.OPEN));
        }

        // Draw a solid, glowing central core to anchor the piece
        g2d.setColor(Color.WHITE);
        g2d.fill(new Ellipse2D.Double(-30, -30, 60, 60));
    }
}