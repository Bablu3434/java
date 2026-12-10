
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class CarRacingGame extends JPanel
        implements ActionListener, KeyListener {

    int carX = 175;
    int enemyX = 100;
    int enemyY = -100;
    int score = 0;
    int speed = 5;

    boolean gameOver = false;

    Timer timer;
    Random random = new Random();

    public CarRacingGame() {
        setFocusable(true);
        addKeyListener(this);

        timer = new Timer(30, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Road
        g.setColor(Color.DARK_GRAY);
        g.fillRect(50, 0, 300, 500);

        // Road lines
        g.setColor(Color.WHITE);
        for (int i = 0; i < 500; i += 100) {
            g.fillRect(195, (i + score * 5) % 500, 10, 50);
        }

        // Player car
        g.setColor(Color.BLUE);
        g.fillRoundRect(carX, 400, 40, 70, 10, 10);

        // Enemy car
        g.setColor(Color.RED);
        g.fillRoundRect(enemyX, enemyY, 40, 70, 10, 10);

        // Score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 25);

        if (gameOver) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 35));
            g.drawString("GAME OVER", 90, 250);

            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Press SPACE to Restart", 95, 290);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (!gameOver) {
            enemyY += speed;

            if (enemyY > 500) {
                enemyY = -100;
                enemyX = 60 + random.nextInt(260);
                score++;
                speed = Math.min(12, 5 + score / 5);
            }

            // Collision Detection
java.awt.Rectangle player =
    new java.awt.Rectangle(carX, 400, 40, 70);

java.awt.Rectangle enemy =
    new java.awt.Rectangle(enemyX, enemyY, 40, 70);

if (player.intersects(enemy)) {
    gameOver = true;
}
        }

        repaint();
    }

    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_LEFT && carX > 55) {
            carX -= 20;
        }

        if (e.getKeyCode() == KeyEvent.VK_RIGHT && carX < 305) {
            carX += 20;
        }

        if (e.getKeyCode() == KeyEvent.VK_SPACE && gameOver) {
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

        CarRacingGame game = new CarRacingGame();

        frame.add(game);
        frame.setSize(420, 540);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
