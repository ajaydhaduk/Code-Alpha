import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomQuoteApp extends JFrame {

    // Simple Quote model
    static class Quote {
        private final String text;
        private final String author;

        public Quote(String text, String author) {
            this.text = text;
            this.author = author;
        }

        public String getText() {
            return text;
        }

        public String getAuthor() {
            return author;
        }
    }

    private final List<Quote> quotes = new ArrayList<>();
    private final Random random = new Random();
    private int lastIndex = -1;

    // UI components
    private JLabel quoteLabel;
    private JLabel authorLabel;
    private JButton newQuoteButton;

    public RandomQuoteApp() {
        setTitle("Random Quote Generator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 300);
        setLocationRelativeTo(null); // center on screen

        initQuotes();
        initUI();
        showRandomQuote();
    }

    private void initQuotes() {
        // You can add or change quotes here
        quotes.add(new Quote(
                "The future depends on what you do today.",
                "Mahatma Gandhi"
        ));
        quotes.add(new Quote(
                "Success is the sum of small efforts, repeated day in and day out.",
                "Robert Collier"
        ));
        quotes.add(new Quote(
                "It does not matter how slowly you go as long as you do not stop.",
                "Confucius"
        ));
        quotes.add(new Quote(
                "Your time is limited, so don’t waste it living someone else’s life.",
                "Steve Jobs"
        ));
        quotes.add(new Quote(
                "The only way to do great work is to love what you do.",
                "Steve Jobs"
        ));
        quotes.add(new Quote(
                "Believe you can and you're halfway there.",
                "Theodore Roosevelt"
        ));
        quotes.add(new Quote(
                "Don’t watch the clock; do what it does. Keep going.",
                "Sam Levenson"
        ));
    }

    private void initUI() {
        // Use a simple layout
        setLayout(new BorderLayout(10, 10));

        // Panel for quote text + author (center)
        JPanel quotePanel = new JPanel();
        quotePanel.setLayout(new BoxLayout(quotePanel, BoxLayout.Y_AXIS));
        quotePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        quotePanel.setBackground(Color.WHITE);

        // Quote label (multi-line using HTML)
        quoteLabel = new JLabel("", SwingConstants.CENTER);
        quoteLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        quoteLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Author label
        authorLabel = new JLabel("", SwingConstants.CENTER);
        authorLabel.setFont(new Font("SansSerif", Font.ITALIC, 16));
        authorLabel.setForeground(new Color(80, 80, 80));
        authorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        authorLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        quotePanel.add(quoteLabel);
        quotePanel.add(authorLabel);

        add(quotePanel, BorderLayout.CENTER);

        // New Quote button at the bottom
        newQuoteButton = new JButton("New Quote");
        newQuoteButton.setFocusPainted(false);
        newQuoteButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        newQuoteButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(newQuoteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Minimal top margin bar
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(topPanel, BorderLayout.NORTH);

        // Button action
        newQuoteButton.addActionListener((ActionEvent e) -> showRandomQuote());

        // Set background for frame content
        getContentPane().setBackground(Color.WHITE);
    }

    private void showRandomQuote() {
        if (quotes.isEmpty()) {
            quoteLabel.setText("<html><div style='text-align:center;'>No quotes available.</div></html>");
            authorLabel.setText("");
            return;
        }

        int index;
        // Ensure we don't repeat the same quote consecutively (if more than 1 quote)
        do {
            index = random.nextInt(quotes.size());
        } while (index == lastIndex && quotes.size() > 1);

        lastIndex = index;
        Quote q = quotes.get(index);

        // Use HTML to allow wrapping and center alignment
        String quoteHtml =
                "<html><div style='text-align:center;'>" +
                        "“" + escapeHtml(q.getText()) + "”" +
                        "</div></html>";

        quoteLabel.setText(quoteHtml);
        authorLabel.setText("- " + q.getAuthor());
    }

    // Simple HTML escaping for quotes and <, >
    private String escapeHtml(String text) {
        if (text == null) return "";
        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RandomQuoteApp app = new RandomQuoteApp();
            app.setVisible(true);
        });
    }
}
