import java.util.HashMap;
import java.util.Scanner;

public class SimpleChatbot {

    public static void main(String[] args) {

        HashMap<String, String> responses = new HashMap<>();

        responses.put("hello", "Hello! How can I help you?");
        responses.put("hi", "Hi there!");
        responses.put("price", "Please check our pricing page.");
        responses.put("contact", "You can contact us at support@example.com");
        responses.put("bye", "Thank you for chatting. Goodbye!");

        Scanner sc = new Scanner(System.in);
        String input;

        System.out.println("Chatbot Started (type 'bye' to exit)");

        while (true) {
            System.out.print("You: ");
            input = sc.nextLine().toLowerCase();

            if (responses.containsKey(input)) {
                System.out.println("Bot: " + responses.get(input));
                if (input.equals("bye")) break;
            } else {
                System.out.println("Bot: Sorry, I didn't understand that.");
            }
        }

        sc.close();
    }
}
