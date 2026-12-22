package de.hass.passwortmanager334.gui.element;

import javax.swing.*;
import java.awt.*;

public class EmptySpacePanel extends JPanel {

    public EmptySpacePanel(int width, int height, Color background){
        super();
        this.setVisible(true);
        this.setEnabled(true);
        this.setBackground(background);
        this.setPreferredSize(new Dimension(width,height));
    }
}
