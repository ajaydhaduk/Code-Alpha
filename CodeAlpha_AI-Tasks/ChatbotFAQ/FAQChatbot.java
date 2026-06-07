import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FAQChatbot {

    // ==== FAQ DATA ====
    static String[] questions = {
        "What is your return policy?",
        "How can I track my order?",
        "What payment methods do you accept?",
        "How do I contact customer service?",
        "Do you offer international shipping?",
        "Can I cancel my order?"
    };

    static String[] answers = {
        "You can return items within 30 days with a valid receipt.",
        "Track your order using the link sent to your email.",
        "We accept credit card, debit card, UPI, and PayPal.",
        "Contact customer service at support@example.com.",
        "Yes, we offer international shipping.",
        "You can cancel your order within 1 hour of placing it."
    };

    // Stopwords
    static java.util.Set<String> stopwords = new java.util.HashSet<>(java.util.Arrays.asList(
            "the","is","a","an","and","to","of","in","on","for",
            "how","what","can","i","you","we","your","our"
    ));

    // ===== Text Preprocessing =====
    static java.util.List<String> preprocess(String text) {
        text = text.toLowerCase().replaceAll("[^a-z0-9 ]", " ");
        String[] words = text.split("\\s+");

        java.util.List<String> tokens = new java.util.ArrayList<>();
        for (String w : words) {
            if (!stopwords.contains(w) && w.length() > 1) {
                tokens.add(stem(w));
            }
        }
        return tokens;
    }

    // Simple stemmer
    static String stem(String word) {
        if (word.endsWith("ing") && word.length() > 4)
            return word.substring(0, word.length() - 3);
        if (word.endsWith("ed") && word.length() > 3)
            return word.substring(0, word.length() - 2);
        if (word.endsWith("s") && word.length() > 2)
            return word.substring(0, word.length() - 1);
        return word;
    }

    // Cosine similarity
    static double cosine(java.util.List<String> q1, java.util.List<String> q2) {
        java.util.Set<String> all = new java.util.HashSet<>(q1);
        all.addAll(q2);

        int[] v1 = new int[all.size()];
        int[] v2 = new int[all.size()];

        int i = 0;
        for (String w : all) {
            v1[i] = java.util.Collections.frequency(q1, w);
            v2[i] = java.util.Collections.frequency(q2, w);
            i++;
        }

        int dot = 0;
        double mag1 = 0, mag2 = 0;

        for (i = 0; i < v1.length; i++) {
            dot += v1[i] * v2[i];
            mag1 += v1[i] * v1[i];
            mag2 += v2[i] * v2[i];
        }

        if (mag1 == 0 || mag2 == 0)
            return 0;
        return dot / (Math.sqrt(mag1) * Math.sqrt(mag2));
    }

    // Get the best matching FAQ answer
    static String getAnswer(String userQ) {
        java.util.List<String> userTok = preprocess(userQ);

        double best = -1;
        int bestIndex = 0;

        for (int i = 0; i < questions.length; i++) {
            java.util.List<String> faqTok = preprocess(questions[i]);
            double score = cosine(userTok, faqTok);

            if (score > best) {
                best = score;
                bestIndex = i;
            }
        }

        if (best < 0.2)
            return "Sorry, I couldn't understand that. Please rephrase.";

        return answers[bestIndex];
    }

    // ==== GUI ====
    public static void main(String[] args) {
        JFrame frame = new JFrame("FAQ Chatbot");
        frame.setSize(600, 500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea chat = new JTextArea();
        chat.setEditable(false);
        chat.setLineWrap(true);
        JScrollPane scroll = new JScrollPane(chat);
        scroll.setBounds(20, 20, 540, 350);
        frame.add(scroll);

        JTextField input = new JTextField();
        input.setBounds(20, 390, 420, 30);
        frame.add(input);

        JButton send = new JButton("Send");
        send.setBounds(460, 390, 100, 30);
        frame.add(send);

        send.addActionListener(e -> {
            String user = input.getText().trim();
            if (user.isEmpty()) return;

            chat.append("You: " + user + "\n");
            String bot = getAnswer(user);
            chat.append("Bot: " + bot + "\n\n");

            input.setText("");
        });

        frame.setVisible(true);
    }
}
