
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {

    int[] x = new int[600];
    int[] y = new int[600];

    int length = 3;
    int foodX, foodY;
    int score = 0;

    char direction = 'R';
    boolean gameOver = false;

    Timer timer;
    Random random = new Random();

    public SnakeGame() {
        setBackground(Color.BLACK);
        setFocusable(true);

        x[0] = 100;
        y[0] = 100;

        createFood();

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {

                int key = e.getKeyCode();

                if (key == KeyEvent.VK_UP && direction != 'D')
                    direction = 'U';

                if (key == KeyEvent.VK_DOWN && direction != 'U')
                    direction = 'D';

                if (key == KeyEvent.VK_LEFT && direction != 'R')
                    direction = 'L';

                if (key == KeyEvent.VK_RIGHT && direction != 'L')
                    direction = 'R';

                if (key == KeyEvent.VK_SPACE && gameOver)
                    restartGame();
            }
        });

        timer = new Timer(100, this);
        timer.start();
    }

    public void createFood() {
        foodX = random.nextInt(29) * 20;
        foodY = random.nextInt(29) * 20;
    }

    public void restartGame() {
        length = 3;
        score = 0;
        direction = 'R';
        gameOver = false;

        x[0] = 100;
        y[0] = 100;

        createFood();
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.RED);
        g.fillOval(foodX, foodY, 20, 20);

        for (int i = 0; i < length; i++) {
            if (i == 0)
                g.setColor(Color.GREEN);
            else
                g.setColor(new Color(0, 180, 0));

            g.fillRect(x[i], y[i], 20, 20);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);

        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 35));
            g.drawString("GAME OVER", 130, 280);

            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Press SPACE to Restart", 120, 320);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (!gameOver) {

            for (int i = length - 1; i > 0; i--) {
                x[i] = x[i - 1];
                y[i] = y[i - 1];
            }

            if (direction == 'U') y[0] -= 20;
            if (direction == 'D') y[0] += 20;
            if (direction == 'L') x[0] -= 20;
            if (direction == 'R') x[0] += 20;

            // Food collision
            if (x[0] == foodX && y[0] == foodY) {
                length++;
                score += 10;
                createFood();
            }

            // Wall collision
            if (x[0] < 0 || x[0] >= 600 ||
                y[0] < 0 || y[0] >= 600) {
                gameOver = true;
            }

            // Self collision
            for (int i = 1; i < length; i++) {
                if (x[0] == x[i] && y[0] == y[i]) {
                    gameOver = true;
                }
            }

            if (gameOver)
                timer.stop();
        }

        repaint();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Snake Game");

        SnakeGame game = new SnakeGame();

        frame.add(game);
        frame.setSize(616, 639);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
