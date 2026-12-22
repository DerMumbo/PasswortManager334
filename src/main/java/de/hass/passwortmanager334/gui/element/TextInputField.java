package de.hass.passwortmanager334.gui.element;

import javax.swing.*;
import java.awt.*;

public class TextInputField extends JTextField {

    public TextInputField(){
        super();
        this.setEnabled(true);
        this.setVisible(true);
        this.setFont(new Font("Arial",Font.PLAIN,12));
        this.setForeground(Color.BLACK);
        this.setBackground(Color.gray);
        this.setPreferredSize(new Dimension(300,50));
        this.setBorder(null);
        this.setColumns(0);
        this.setSelectedTextColor(Color.red);
    }
}
