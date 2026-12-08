
import javax.swing.*;
import java.awt.*;

public class Main extends JPanel {

    private int carX = -150;
    private int cloudX = 0;
    private int light = 0;

    public Main() {
        Timer timer = new Timer(30, e -> {
            carX += 3;
            cloudX += 1;

            if (carX > getWidth()) {
                carX = -150;
            }

            if (cloudX > getWidth()) {
                cloudX = -150;
            }

            repaint();
        });

        // Change traffic light every 3 seconds
        Timer lightTimer = new Timer(3000, e -> {
            light = (light + 1) % 3;
            repaint();
        });

        timer.start();
        lightTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // Sky
        g2.setColor(new Color(135, 206, 235));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Sun
        g2.setColor(Color.ORANGE);
        g2.fillOval(650, 40, 90, 90);

        // Clouds
        g2.setColor(Color.WHITE);
        g2.fillOval(cloudX + 50, 60, 80, 40);
        g2.fillOval(cloudX + 90, 45, 80, 50);
        g2.fillOval(cloudX + 130, 60, 80, 40);

        // Buildings
        g2.setColor(new Color(80, 90, 110));
        g2.fillRect(50, 160, 100, 190);
        g2.fillRect(180, 120, 120, 230);
        g2.fillRect(330, 180, 110, 170);
        g2.fillRect(480, 100, 130, 250);

        // Building windows
        g2.setColor(Color.YELLOW);
        for (int x = 65; x < 140; x += 30) {
            for (int y = 180; y < 330; y += 40) {
                g2.fillRect(x, y, 12, 18);
            }
        }

        // Road
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(0, 350, getWidth(), 180);

        // Road lines
        g2.setColor(Color.WHITE);
        for (int x = 0; x < getWidth(); x += 100) {
            g2.fillRect(x, 435, 50, 6);
        }

        // Traffic signal
        g2.setColor(Color.BLACK);
        g2.fillRoundRect(700, 160, 55, 150, 15);

        g2.setColor(light == 0 ? Color.RED : Color.GRAY);
        g2.fillOval(712, 170, 30, 30);

        g2.setColor(light == 1 ? Color.YELLOW : Color.GRAY);
        g2.fillOval(712, 220, 30, 30);

        g2.setColor(light == 2 ? Color.GREEN : Color.GRAY);
        g2.fillOval(712, 270, 30, 30);

        // Car body
        g2.setColor(Color.RED);
        g2.fillRoundRect(carX, 380, 130, 45, 15);

        // Car roof
        g2.setColor(Color.RED);
        g2.fillRoundRect(carX + 30, 350, 70, 45, 15);

        // Windows
        g2.setColor(Color.CYAN);
        g2.fillRect(carX + 42, 358, 23, 25);
        g2.fillRect(carX + 70, 358, 23, 25);

        // Wheels
        g2.setColor(Color.BLACK);
        g2.fillOval(carX + 20, 410, 30, 30);
        g2.fillOval(carX + 90, 410, 30, 30);

        g2.setColor(Color.WHITE);
        g2.fillOval(carX + 29, 419, 12, 12);
        g2.fillOval(carX + 99, 419, 12, 12);

        // Title
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 24));
        g2.drawString("JAVA ANIMATION PROJECT", 20, 40);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Animation");
        Main animation = new Main();

        frame.add(animation);
        frame.setSize(850, 570);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
