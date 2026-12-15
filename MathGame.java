import java.util.Scanner;
import java.util.Random;

public class MathGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;

        System.out.println("===== MATH CHALLENGE =====");

        for (int i = 1; i <= 10; i++) {

            int a = random.nextInt(100) + 1;
            int b = random.nextInt(100) + 1;

            System.out.println("\nQuestion " + i);
            System.out.print(a + " + " + b + " = ");

            int answer = sc.nextInt();

            if (answer == a + b) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong! Answer: " + (a + b));
            }
        }

        System.out.println("\n===== GAME OVER =====");
        System.out.println("Your Score: " + score + "/10");

        sc.close();
    }
}