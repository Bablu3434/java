
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MarioGame extends JPanel implements ActionListener, KeyListener {

    Timer timer;

    int playerX = 80;
    int playerY = 350;
    int playerWidth = 40;
    int playerHeight = 50;

    int velocityY = 0;
    int speed = 5;

    boolean left, right;
    boolean onGround = false;
    boolean gameOver = false;

    int score = 0;

    ArrayList<java.awt.Rectangle> platforms = new ArrayList<>();
    ArrayList<java.awt.Rectangle> coins = new ArrayList<>();

    java.awt.Rectangle player;

    public MarioGame() {
        setPreferredSize(new Dimension(800, 500));
        setBackground(new Color(135, 206, 235));

        addKeyListener(this);
        setFocusable(true);

        // Platforms
        platforms.add(new java.awt.Rectangle(0, 430, 800, 70));
        platforms.add(new java.awt.Rectangle(180, 340, 120, 20));
        platforms.add(new java.awt.Rectangle(380, 280, 120, 20));
        platforms.add(new java.awt.Rectangle(580, 340, 120, 20));

        // Coins
        coins.add(new java.awt.Rectangle(210, 300, 20, 20));
        coins.add(new java.awt.Rectangle(410, 240, 20, 20));
        coins.add(new java.awt.Rectangle(610, 300, 20, 20));

        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Sky
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 800, 500);

        // Clouds
        g.setColor(Color.WHITE);
        g.fillOval(100, 60, 80, 40);
        g.fillOval(130, 45, 80, 50);
        g.fillOval(500, 80, 100, 40);

        // Ground and platforms
        g.setColor(new Color(100, 200, 80));

        for (java.awt.Rectangle platform : platforms) {
            g.fillRect(
                platform.x,
                platform.y,
                platform.width,
                platform.height
            );
        }

        // Coins
        g.setColor(Color.YELLOW);

        for (java.awt.Rectangle coin : coins) {
            g.fillOval(coin.x, coin.y, coin.width, coin.height);
        }

        // Player
        g.setColor(Color.RED);
        g.fillRect(playerX, playerY, playerWidth, playerHeight);

        // Player face
        g.setColor(Color.WHITE);
        g.fillOval(playerX + 25, playerY + 10, 8, 8);

        // Score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("Score: " + score, 20, 30);

        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 270, 220);

            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press R to Restart", 310, 260);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            movePlayer();
            collectCoins();
            checkGameOver();
        }

        repaint();
    }

    void movePlayer() {
        if (left) {
            playerX -= speed;
        }

        if (right) {
            playerX += speed;
        }

        // Gravity
        velocityY += 1;
        playerY += velocityY;

        onGround = false;

        player = new java.awt.Rectangle(
            playerX, playerY,
            playerWidth, playerHeight
        );

        for (java.awt.Rectangle platform : platforms) {

            if (player.intersects(platform)
                    && velocityY >= 0
                    && playerY + playerHeight - velocityY
                       <= platform.y) {

                playerY = platform.y - playerHeight;
                velocityY = 0;
                onGround = true;
            }
        }

        // Screen boundaries
        if (playerX < 0) {
            playerX = 0;
        }

        if (playerX > 760) {
            playerX = 760;
        }
    }

    void collectCoins() {
        player = new java.awt.Rectangle(
            playerX, playerY,
            playerWidth, playerHeight
        );

        coins.removeIf(coin -> {
            if (player.intersects(coin)) {
                score += 10;
                return true;
            }
            return false;
        });
    }

    void checkGameOver() {
        if (playerY > 500) {
            gameOver = true;
            timer.stop();
        }
    }

    void restartGame() {
        playerX = 80;
        playerY = 350;
        velocityY = 0;
        score = 0;
        gameOver = false;

        coins.clear();
        coins.add(new java.awt.Rectangle(210, 300, 20, 20));
        coins.add(new java.awt.Rectangle(410, 240, 20, 20));
        coins.add(new java.awt.Rectangle(610, 300, 20, 20));

        timer.start();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT ||
                key == KeyEvent.VK_A) {
            left = true;
        }

        if (key == KeyEvent.VK_RIGHT ||
                key == KeyEvent.VK_D) {
            right = true;
        }

        if (key == KeyEvent.VK_SPACE && onGround) {
            velocityY = -17;
            onGround = false;
        }

        if (key == KeyEvent.VK_R && gameOver) {
            restartGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT ||
                key == KeyEvent.VK_A) {
            left = false;
        }

        if (key == KeyEvent.VK_RIGHT ||
                key == KeyEvent.VK_D) {
            right = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Mario Style Game");

        MarioGame game = new MarioGame();

        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);

        game.requestFocusInWindow();
    }
}
