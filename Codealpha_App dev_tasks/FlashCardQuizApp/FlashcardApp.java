import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class FlashcardApp extends JFrame {

    // Simple Flashcard model
    static class Flashcard {
        private int id;
        private String question;
        private String answer;

        public Flashcard(int id, String question, String answer) {
            this.id = id;
            this.question = question;
            this.answer = answer;
        }

        public int getId() { return id; }
        public String getQuestion() { return question; }
        public void setQuestion(String question) { this.question = question; }
        public String getAnswer() { return answer; }
        public void setAnswer(String answer) { this.answer = answer; }
    }

    // Data
    private List<Flashcard> cards = new ArrayList<>();
    private int currentIndex = -1;
    private boolean showingAnswer = false;
    private int nextId = 1;

    // UI components
    private JTextArea cardTextArea;
    private JLabel statusLabel;
    private JButton showAnswerButton;
    private JButton prevButton;
    private JButton nextButton;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;

    public FlashcardApp() {
        setTitle("Flashcard Quiz App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null); // center on screen

        initSampleData();
        initUI();
        updateCardView();
    }

    private void initSampleData() {
        addFlashcard("What is the capital of India?", "New Delhi");
        addFlashcard("What does JVM stand for?", "Java Virtual Machine");
        addFlashcard("OOP: What is inheritance?", "Mechanism where one class acquires properties of another.");
        if (!cards.isEmpty()) {
            currentIndex = 0;
        }
    }

    private void initUI() {
        // Main layout
        setLayout(new BorderLayout(10, 10));

        // Card text area (center)
        cardTextArea = new JTextArea();
        cardTextArea.setFont(new Font("SansSerif", Font.PLAIN, 18));
        cardTextArea.setLineWrap(true);
        cardTextArea.setWrapStyleWord(true);
        cardTextArea.setEditable(false);
        cardTextArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(cardTextArea);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel: navigation + Show Answer + status
        JPanel bottomPanel = new JPanel(new BorderLayout());

        // Navigation buttons
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        prevButton = new JButton("Previous");
        showAnswerButton = new JButton("Show Answer");
        nextButton = new JButton("Next");

        navPanel.add(prevButton);
        navPanel.add(showAnswerButton);
        navPanel.add(nextButton);

        bottomPanel.add(navPanel, BorderLayout.CENTER);

        // Status label
        statusLabel = new JLabel("No cards", SwingConstants.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // Top panel: Add / Edit / Delete
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        addButton = new JButton("Add");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        topPanel.add(addButton);
        topPanel.add(editButton);
        topPanel.add(deleteButton);

        add(topPanel, BorderLayout.NORTH);

        // Attach listeners
        showAnswerButton.addActionListener(e -> toggleAnswer());
        nextButton.addActionListener(e -> nextCard());
        prevButton.addActionListener(e -> prevCard());
        addButton.addActionListener(e -> addCardDialog());
        editButton.addActionListener(e -> editCardDialog());
        deleteButton.addActionListener(e -> deleteCurrentCard());

        // Keyboard shortcuts (optional)
        setupKeyBindings();
    }

    private void setupKeyBindings() {
        // Space = show/hide answer
        cardTextArea.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), "toggleAnswer");
        cardTextArea.getActionMap().put("toggleAnswer", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toggleAnswer();
            }
        });

        // Right arrow = next
        cardTextArea.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "nextCard");
        cardTextArea.getActionMap().put("nextCard", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nextCard();
            }
        });

        // Left arrow = previous
        cardTextArea.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "prevCard");
        cardTextArea.getActionMap().put("prevCard", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prevCard();
            }
        });
    }

    // ========== Core logic ==========

    private void addFlashcard(String question, String answer) {
        Flashcard card = new Flashcard(nextId++, question, answer);
        cards.add(card);
        if (currentIndex == -1) {
            currentIndex = 0;
        }
    }

    private void toggleAnswer() {
        if (cards.isEmpty()) return;
        showingAnswer = !showingAnswer;
        updateCardView();
    }

    private void nextCard() {
        if (cards.isEmpty()) return;
        if (currentIndex < cards.size() - 1) {
            currentIndex++;
        } else {
            // stay on last or wrap to first
            // currentIndex = 0; // uncomment to wrap
        }
        showingAnswer = false;
        updateCardView();
    }

    private void prevCard() {
        if (cards.isEmpty()) return;
        if (currentIndex > 0) {
            currentIndex--;
        } else {
            // stay on first or wrap to last
            // currentIndex = cards.size() - 1; // uncomment to wrap
        }
        showingAnswer = false;
        updateCardView();
    }

    private void deleteCurrentCard() {
        if (cards.isEmpty() || currentIndex < 0) return;

        int option = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this flashcard?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (option != JOptionPane.YES_OPTION) return;

        cards.remove(currentIndex);

        if (cards.isEmpty()) {
            currentIndex = -1;
        } else if (currentIndex >= cards.size()) {
            currentIndex = cards.size() - 1;
        }

        showingAnswer = false;
        updateCardView();
    }

    private void addCardDialog() {
        JTextArea questionArea = new JTextArea(5, 20);
        JTextArea answerArea = new JTextArea(5, 20);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        answerArea.setLineWrap(true);
        answerArea.setWrapStyleWord(true);

        JPanel panel = new JPanel(new GridLayout(4, 1, 5, 5));
        panel.add(new JLabel("Question:"));
        panel.add(new JScrollPane(questionArea));
        panel.add(new JLabel("Answer:"));
        panel.add(new JScrollPane(answerArea));

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Add Flashcard",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            String q = questionArea.getText().trim();
            String a = answerArea.getText().trim();
            if (q.isEmpty() || a.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Question and Answer cannot be empty.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            addFlashcard(q, a);
            currentIndex = cards.size() - 1; // jump to new card
            showingAnswer = false;
            updateCardView();
        }
    }

    private void editCardDialog() {
        if (cards.isEmpty() || currentIndex < 0) return;
        Flashcard current = cards.get(currentIndex);

        JTextArea questionArea = new JTextArea(current.getQuestion(), 5, 20);
        JTextArea answerArea = new JTextArea(current.getAnswer(), 5, 20);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        answerArea.setLineWrap(true);
        answerArea.setWrapStyleWord(true);

        JPanel panel = new JPanel(new GridLayout(4, 1, 5, 5));
        panel.add(new JLabel("Question:"));
        panel.add(new JScrollPane(questionArea));
        panel.add(new JLabel("Answer:"));
        panel.add(new JScrollPane(answerArea));

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Edit Flashcard",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            String q = questionArea.getText().trim();
            String a = answerArea.getText().trim();
            if (q.isEmpty() || a.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Question and Answer cannot be empty.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            current.setQuestion(q);
            current.setAnswer(a);
            showingAnswer = false;
            updateCardView();
        }
    }

    private void updateCardView() {
        if (cards.isEmpty() || currentIndex < 0) {
            cardTextArea.setText("No flashcards yet.\nClick 'Add' to create one.");
            statusLabel.setText("0 of 0");
            showAnswerButton.setEnabled(false);
            prevButton.setEnabled(false);
            nextButton.setEnabled(false);
            editButton.setEnabled(false);
            deleteButton.setEnabled(false);
        } else {
            Flashcard current = cards.get(currentIndex);
            if (showingAnswer) {
                cardTextArea.setText(current.getAnswer());
                showAnswerButton.setText("Show Question");
            } else {
                cardTextArea.setText(current.getQuestion());
                showAnswerButton.setText("Show Answer");
            }
            statusLabel.setText("Card " + (currentIndex + 1) + " of " + cards.size());

            showAnswerButton.setEnabled(true);
            prevButton.setEnabled(currentIndex > 0);
            nextButton.setEnabled(currentIndex < cards.size() - 1);
            editButton.setEnabled(true);
            deleteButton.setEnabled(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlashcardApp app = new FlashcardApp();
            app.setVisible(true);
        });
    }
}
