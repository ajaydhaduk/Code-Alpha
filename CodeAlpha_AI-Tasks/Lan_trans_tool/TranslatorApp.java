import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class TranslatorApp {

    public static void main(String[] args) {
        createGUI();
    }

    private static void createGUI() {
        JFrame frame = new JFrame("Language Translation Tool");
        frame.setSize(600, 430);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lbl1 = new JLabel("Enter Text:");
        lbl1.setBounds(20, 20, 120, 25);
        frame.add(lbl1);

        JTextArea inputArea = new JTextArea();
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        JScrollPane scroll1 = new JScrollPane(inputArea);
        scroll1.setBounds(20, 50, 550, 100);
        frame.add(scroll1);

        String[] languages = {"en", "hi", "gu", "fr", "es"};
        JComboBox<String> fromBox = new JComboBox<>(languages);
        JComboBox<String> toBox = new JComboBox<>(languages);

        fromBox.setBounds(20, 160, 120, 25);
        toBox.setBounds(160, 160, 120, 25);

        frame.add(fromBox);
        frame.add(toBox);

        JButton translateBtn = new JButton("Translate");
        translateBtn.setBounds(300, 160, 120, 25);
        frame.add(translateBtn);

        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        JScrollPane scroll2 = new JScrollPane(outputArea);
        scroll2.setBounds(20, 200, 550, 120);
        frame.add(scroll2);

        JLabel status = new JLabel("");
        status.setBounds(140, 350, 400, 25);
        status.setForeground(Color.RED);
        frame.add(status);

        JButton copyBtn = new JButton("Copy");
        copyBtn.setBounds(20, 350, 100, 25);
        frame.add(copyBtn);

        translateBtn.addActionListener(e -> {
            String text = inputArea.getText().trim();
            if (text.isEmpty()) {
                status.setText("Enter text to translate!");
                return;
            }

            String from = (String) fromBox.getSelectedItem();
            String to = (String) toBox.getSelectedItem();

            try {
                String translated = googleTranslate(text, from, to);
                outputArea.setText(translated);
                status.setText("Done");
            } catch (Exception ex) {
                status.setText("Translation failed");
            }
        });

        copyBtn.addActionListener(e -> {
            Toolkit.getDefaultToolkit().getSystemClipboard()
                    .setContents(new StringSelection(outputArea.getText()), null);
            status.setText("Copied");
        });

        frame.setVisible(true);
    }

    // REAL Google Translate (unofficial but works)
    private static String googleTranslate(String text, String source, String target) throws Exception {
        String urlStr = "https://translate.googleapis.com/translate_a/single?client=gtx&sl="
                        + source + "&tl=" + target + "&dt=t&q="
                        + URLEncoder.encode(text, "UTF-8");

        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestProperty("User-Agent", "Mozilla/5.0");

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            sb.append(line);
        }

        // Response example:
        // [[["नमस्ते","hello",null,null,...]]]
        String result = sb.toString();

        // Extract translated text
        result = result.substring(4, result.indexOf("\",\""));  // simplest stable extraction

        return result;
    }
}
