package org.example;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Главное окно приложения "Шифратор Цезаря".
 * Реализовано на основе Swing.
 */
public class CaesarApp extends JFrame {

    private JTextArea inputArea;
    private JTextArea outputArea;
    private JTextField keyField;
    private JComboBox<String> languageBox;
    private JLabel statusLabel;

    public CaesarApp() {
        setTitle("Шифратор Цезаря");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        // Панель для ввода исходного текста
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createTitledBorder("Исходный текст"));
        inputArea = new JTextArea(5, 40);
        inputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        topPanel.add(new JScrollPane(inputArea), BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // Панель управления (кнопки, ключ, язык)
        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.add(new JLabel("Ключ:"));
        keyField = new JTextField("3", 5);
        controlPanel.add(keyField);
        controlPanel.add(new JLabel("Язык:"));
        languageBox = new JComboBox<>(new String[]{"Английский", "Русский"});
        controlPanel.add(languageBox);

        JButton encryptButton = new JButton("Зашифровать");
        JButton decryptButton = new JButton("Расшифровать");
        JButton clearButton = new JButton("Очистить");

        controlPanel.add(encryptButton);
        controlPanel.add(decryptButton);
        controlPanel.add(clearButton);

        add(controlPanel, BorderLayout.CENTER);

        // Панель для вывода результата
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createTitledBorder("Зашифрованный / Расшифрованный текст"));
        outputArea = new JTextArea(5, 40);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setBackground(new Color(245, 245, 245));
        resultPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Разделительная панель для разделения ввода и вывода
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(inputArea),
                resultPanel);
        splitPane.setResizeWeight(0.5);

        getContentPane().removeAll();
        add(splitPane, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.NORTH);

        // Строка состояния
        statusLabel = new JLabel("Готово");
        statusLabel.setBorder(BorderFactory.createLoweredBevelBorder());
        add(statusLabel, BorderLayout.SOUTH);

        // Обработчики событий
        encryptButton.addActionListener(e -> processText(true));
        decryptButton.addActionListener(e -> processText(false));
        clearButton.addActionListener(e -> {
            inputArea.setText("");
            outputArea.setText("");
            keyField.setText("3");
            statusLabel.setText("Поля очищены");
        });

        setSize(600, 500);
        setLocationRelativeTo(null);
    }

    /**
     * Метод обработки текста шифрование или дешифрование.
     * @param encrypt true шифровать, false дешифровать
     */
    private void processText(boolean encrypt) {
        String input = inputArea.getText();
        if (input.trim().isEmpty()) {
            statusLabel.setText("Ошибка: введите текст для обработки");
            outputArea.setText("");
            return;
        }

        int key;
        try {
            key = Integer.parseInt(keyField.getText().trim());
        } catch (NumberFormatException e) {
            statusLabel.setText("Ошибка: ключ должен быть целым числом");
            outputArea.setText("");
            return;
        }

        boolean isCyrillic = "Русский".equals(languageBox.getSelectedItem());
        boolean hasCyrillic = input.chars().anyMatch(c -> c >= 1040 && c <= 1103 || c == 1025 || c == 1105);
        boolean hasLatin = input.chars().anyMatch(c -> c >= 65 && c <= 90 || c >= 97 && c <= 122);

        if (!isCyrillic && hasCyrillic) {
            statusLabel.setText("Предупреждение: выбран не подходящий алфавит ");
        } else if (isCyrillic && hasLatin) {
            statusLabel.setText("Предупреждение: выбран не подходящий алфавит ");
        }

        // Используем метод encryptWithInfo из CaesarCipher
        CaesarCipher.EncryptionResult result = encrypt
                ? CaesarCipher.encryptWithInfo(input, key, isCyrillic)
                : CaesarCipher.encryptWithInfo(input, -key, isCyrillic);

        if (result.text == null) {
            outputArea.setText("");
            statusLabel.setText("Ошибка: внутренняя ошибка при шифровании");
        } else if (result.text.isEmpty()) {
            outputArea.setText("");
            statusLabel.setText("Результат пустой");
        } else {
            outputArea.setText(result.text);
            if (result.wasModified) {
                statusLabel.setText("Операция выполнена успешно");
            } else {
                statusLabel.setText("Текст не был изменён (нет символов для шифрования)");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new CaesarApp().setVisible(true);
        });
    }
}