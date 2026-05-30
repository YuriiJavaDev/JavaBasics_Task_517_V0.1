package com.yurii.pavlenko.app;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.Random;

/**
 * Custom frame architecture compiling an entirely keyboard-driven workspace matrix via Key Bindings.
 */
public class MiniApp extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MiniApp app = new MiniApp();
            app.setVisible(true);
        });
    }

    /**
     * Constructs the window layout framework and binds advanced input hotkeys.
     */
    public MiniApp() {
        super("Hotkey-Driven Mini App");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        // Core single root presentation panel container matching structural requirements
        JPanel rootPanel = new JPanel(new BorderLayout());
        rootPanel.setBackground(Color.LIGHT_GRAY);
        add(rootPanel);

        // Instantiate the workspace multiline text component
        JTextArea textArea = new JTextArea("Type something here..." +
                "\nUse shortcuts:\n- Ctrl+S to Save\n- ESC to Clear Text\n- Ctrl+L to Reset Color\n- Ctrl+Shift+C for Random Color");
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        // Wrap the editing workspace into a scroll window layer and mount onto the center
        rootPanel.add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Configure the physical keystroke registration definitions
        KeyStroke saveStroke = KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK);
        KeyStroke clearTextStroke = KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0);
        KeyStroke clearBgStroke = KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK);

        // Bonus multi-modifier configuration: bitwise OR combines CTRL and SHIFT masks seamlessly
        KeyStroke randomBgStroke = KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK);

        // Define unique abstract named action tokens
        String saveToken = "saveTextAction";
        String clearTextToken = "clearTextAction";
        String clearBgToken = "clearBackgroundAction";
        String randomBgToken = "randomBackgroundAction";

        // Extract focus-independent maps from the unified root panel substrate
        InputMap inputMap = rootPanel.getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = rootPanel.getActionMap();

        // Populate the InputMap lookup matrix linking keys to unique tokens
        inputMap.put(saveStroke, saveToken);
        inputMap.put(clearTextStroke, clearTextToken);
        inputMap.put(clearBgStroke, clearBgToken);
        inputMap.put(randomBgStroke, randomBgToken);

        // Bind the ActionMap tokens to individual targeted execution blocks
        actionMap.put(saveToken, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Saving... Content:");
                System.out.println(textArea.getText());
                System.out.println("----------------------------------------");
            }
        });

        actionMap.put(clearTextToken, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setText("");
            }
        });

        actionMap.put(clearBgToken, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setBackground(Color.WHITE);
                textArea.setForeground(Color.BLACK);
            }
        });

        actionMap.put(randomBgToken, new AbstractAction() {
            private final Random random = new Random();

            @Override
            public void actionPerformed(ActionEvent e) {
                // Generate randomized RGB metrics to update the editor container properties
                int r = random.nextInt(256);
                int g = random.nextInt(256);
                int b = random.nextInt(256);

                Color randomColor = new Color(r, g, b);
                textArea.setBackground(randomColor);

                double luma = 0.299 * r + 0.587 * g + 0.114 * b;
                textArea.setForeground(luma < 128 ? Color.WHITE : Color.BLACK);
            }
        });
    }
}
