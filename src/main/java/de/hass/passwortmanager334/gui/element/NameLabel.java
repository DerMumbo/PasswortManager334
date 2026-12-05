package de.hass.passwortmanager334.gui.element;

import javax.swing.*;
import java.awt.*;

public class NameLabel extends JLabel {

    private static final Font STANDARD_FONT = new Font("Arial",Font.PLAIN,14);

    public NameLabel(String text){
        this.setName(text);
        this.setText(text);
        this.setPreferredSize(new Dimension(200,50));
        this.setForeground(Color.BLACK);
        this.setFont(STANDARD_FONT);
        this.setBorder(null);
        this.setEnabled(true);
        this.setVisible(true);
        this.setHorizontalTextPosition(CENTER);
        this.setVerticalTextPosition(CENTER);
        this.setHorizontalAlignment(CENTER);
        this.setVerticalTextPosition(CENTER);
        this.setAlignmentX(CENTER);
        this.setAlignmentY(CENTER);
        this.updateUI();
    }

    public void updateText(String newText){
        this.setText(newText);
        this.updateUI();
    }
}
