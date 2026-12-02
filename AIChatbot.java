
import java.util.Scanner;

public class AIChatbot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("🤖 AI Chatbot Started!");
        System.out.println("Type 'exit' to stop.");

        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            if (input.equals("exit")) {
                System.out.println("AI: Goodbye!");
                break;
            } else if (input.contains("hello")) {
                System.out.println("AI: Hello! How can I help you?");
            } else if (input.contains("your name")) {
                System.out.println("AI: I am Java AI Bot.");
            } else if (input.contains("java")) {
                System.out.println("AI: Java is a powerful programming language.");
            } else if (input.contains("help")) {
                System.out.println("AI: Tell me what you want to learn.");
            } else {
                System.out.println("AI: Interesting! Tell me more.");
            }
        }

        sc.close();
    }
}
