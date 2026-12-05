package de.hass.passwortmanager334.gui.element;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class PWButton extends JButton {

    private static final Border STANDARD_BORDER = null;
    private static final Color BACKGROUND_COLOR = Color.BLACK;
    private static final Color FOREGROUND_COLOR = Color.white;
    private static final Font STANDARD_FONT = new Font("Arial",Font.PLAIN,14);

    public PWButton(String text,int width,int height){
        super();
        this.setBorder(STANDARD_BORDER);
        this.setEnabled(true);
        this.setVisible(true);
        this.setForeground(FOREGROUND_COLOR);
        this.setBackground(BACKGROUND_COLOR);
        this.setFont(STANDARD_FONT);
        this.setPreferredSize(new Dimension(width,height));
        this.setText(text);
        this.setName(text);
    }

}
