package de.hass.passwortmanager334.gui.element;

import javax.swing.*;
import java.awt.*;

public class NameTextField extends JTextField {

    public NameTextField(){
        super();
        this.setPreferredSize(new Dimension(200,50));
        this.setEnabled(true);
        this.setVisible(true);
        this.setForeground(Color.black);
        this.setBackground(Color.white);
    }
}
