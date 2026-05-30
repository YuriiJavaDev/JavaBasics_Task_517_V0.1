# Component Event Interaction: Hotkey-Driven Mini App (JavaBasics_Task_517_V0.1)

## 📖 Description
In expert-level user interface design, eliminating heavy mouse-clicking reliance in favor of seamless keyboard navigation increases operational throughput. This project builds a consolidated workspace macro-engine bound entirely onto Java Swing's **Key Bindings** infrastructure (`InputMap` and `ActionMap`). Operating within a singular root **`JPanel`** substrate enclosing a scrollable **`JTextArea`**, the application registers four distinct hotkey tracking vectors. Users can stream real-time data to console logs, purge active document layouts, wipe background properties back to neutral, or randomize rendering properties across multi-modifier stroke dispatches (`CTRL + SHIFT + C`).

## 📋 Requirements Compliance
- **Root Architecture Integration**: Consolidated all components inside a single structured root `JPanel`.
- **Stream I/O Capture (`CTRL + S`)**: Routed text character extraction directly into system standard output logs.
- **Buffer Cleansing Matrix (`ESCAPE`)**: Reset the workspace editor text canvas to an empty state seamlessly.
- **Layout Reset Action (`CTRL + L`)**: Cleared the panel resource background back to standard default gray tones.
- **Multi-Modifier Bonus (`CTRL + SHIFT + C`)**: Programmed a complex masking profile to generate random workspace color transitions.
- **Key Bindings Standard**: Discarded obsolete mouse listener triggers in favor of focus-independent event mapping.

## 🚀 Architectural Stack
- Java 17+ (Java AWT Event Delegation Model, Java Swing)

## 🏗️ Implementation Details
- **MiniApp**: Main execution frame hosting core subviews and wiring structural mapping lookup tables.

## 📋 Expected result
- Pressing `CTRL + S` logs current text field content to the console.
- Pressing `ESCAPE` clears the entire text area.
- Pressing `CTRL + L` resets the panel background to `Color.LIGHT_GRAY`.
- Pressing `CTRL + SHIFT + C` randomizes the workspace panel color dynamically.

## 💻 Code Example

Project Structure:

    JavaBasics_Task_517/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── MiniApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.Random;

public class MiniApp extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MiniApp app = new MiniApp();
            app.setVisible(true);
        });
    }

    public MiniApp() {
        super("Hotkey-Driven Mini App");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel(new BorderLayout());
        rootPanel.setBackground(Color.LIGHT_GRAY);
        add(rootPanel);

        JTextArea textArea = new JTextArea("Type something here..." +
                "\nUse shortcuts:\n- Ctrl+S to Save\n- ESC to Clear Text\n- Ctrl+L to Reset Color\n- Ctrl+Shift+C for Random Color");
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        rootPanel.add(new JScrollPane(textArea), BorderLayout.CENTER);

        KeyStroke saveStroke = KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK);
        KeyStroke clearTextStroke = KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0);
        KeyStroke clearBgStroke = KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK);
        KeyStroke randomBgStroke = KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK);

        String saveToken = "saveTextAction";
        String clearTextToken = "clearTextAction";
        String clearBgToken = "clearBackgroundAction";
        String randomBgToken = "randomBackgroundAction";

        InputMap inputMap = rootPanel.getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = rootPanel.getActionMap();

        inputMap.put(saveStroke, saveToken);
        inputMap.put(clearTextStroke, clearTextToken);
        inputMap.put(clearBgStroke, clearBgToken);
        inputMap.put(randomBgStroke, randomBgToken);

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
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
