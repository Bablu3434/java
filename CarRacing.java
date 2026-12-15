
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.awt.Rectangle;

public class CarRacing extends JPanel implements ActionListener, KeyListener {

    int carX = 175;
    int carY = 500;
    int enemyX = 100;
    int enemyY = -100;
    int score = 0;
    int speed = 5;
    boolean gameOver = false;

    Timer timer = new Timer(20, this);
    Random random = new Random();

    public CarRacing() {
        setFocusable(true);
        addKeyListener(this);
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Road
        g.setColor(Color.DARK_GRAY);
        g.fillRect(50, 0, 300, 600);

        // Road borders
        g.setColor(Color.WHITE);
        g.fillRect(50, 0, 5, 600);
        g.fillRect(345, 0, 5, 600);

        // Road lines
        for (int i = 0; i < 600; i += 100) {
            g.fillRect(195, (i + score * 5) % 600, 10, 50);
        }

        // Player car
        g.setColor(Color.BLUE);
        g.fillRoundRect(carX, carY, 40, 70, 10, 10);

        // Enemy car
        g.setColor(Color.RED);
        g.fillRoundRect(enemyX, enemyY, 40, 70, 10, 10);

        // Score
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);

        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 35));
            g.drawString("GAME OVER", 90, 280);
            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Press ENTER to Restart", 90, 320);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            enemyY += speed;

            if (enemyY > 600) {
                enemyY = -100;
                enemyX = 70 + random.nextInt(260);
                score++;
                if (score % 5 == 0) speed++;
            }

            Rectangle player = new Rectangle(carX, carY, 40, 70);
Rectangle enemy = new Rectangle(enemyX, enemyY, 40, 70);

// Collision Detection
if (player.intersects(enemy)) {
    gameOver = true;
}
        }

        repaint();
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT && carX > 60)
            carX -= 20;

        if (e.getKeyCode() == KeyEvent.VK_RIGHT && carX < 300)
            carX += 20;

        if (e.getKeyCode() == KeyEvent.VK_ENTER && gameOver) {
            carX = 175;
            enemyY = -100;
            score = 0;
            speed = 5;
            gameOver = false;
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Car Racing Game");
        CarRacing game = new CarRacing();

        frame.add(game);
        frame.setSize(415, 640);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
