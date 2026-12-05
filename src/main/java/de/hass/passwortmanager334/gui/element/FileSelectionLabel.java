package de.hass.passwortmanager334.gui.element;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class FileSelectionLabel extends JLabel {

    private static final Border STANDARD_BORDER = null;
    private static final Color BACKGROUND_COLOR = Color.BLACK;
    private static final Color FOREGROUND_COLOR = Color.white;
    private static final Font STANDARD_FONT = new Font("Arial",Font.PLAIN,14);

    public FileSelectionLabel(String text, int width, int height){
        super();
        this.setText(text);
        this.setName(text);
        this.setPreferredSize(new Dimension(width,height));
        this.setFont(STANDARD_FONT);
        this.setForeground(FOREGROUND_COLOR);
        this.setBackground(BACKGROUND_COLOR);
        this.setBorder(STANDARD_BORDER);
        this.setVisible(true);
        this.setEnabled(true);
    }
}
