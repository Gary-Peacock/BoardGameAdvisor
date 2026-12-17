package com.sample;

import java.awt.GridLayout;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class Gui {

    public static Object askSingleChoice(String title, String question, Object[] answers, String[] labels) {
        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel(question));
        ButtonGroup group = new ButtonGroup();
        JRadioButton[] buttons = new JRadioButton[answers.length];
        for (int i = 0; i < answers.length; i++) {
            buttons[i] = new JRadioButton(labels[i]);
            group.add(buttons[i]);
            panel.add(buttons[i]);
        }
        while (true) {
            int result = JOptionPane.showConfirmDialog(null, panel, title,
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (result != JOptionPane.OK_OPTION) {
                System.exit(0);
            }
            for (int i = 0; i < buttons.length; i++) {
                if (buttons[i].isSelected()) {
                    return answers[i];
                }
            }
        }
    }

    public static void showMessage(String title, String message) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.INFORMATION_MESSAGE);
    }
}