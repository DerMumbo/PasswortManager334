package de.hass.passwortmanager334.gui.element;

import de.hass.passwortmanager334.model.Entry;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class EntryPanel extends JPanel {

    private static final Color PANEL_COLOR = Color.DARK_GRAY;
    private static final Dimension PANEL_SIZE = new Dimension(1000,50);
    private static final String HIDDEN_STARS = "********";

    private boolean isShown = false;

    public EntryPanel(Entry entry,JPanel mainPanel) {
        super();
        EntryPanel tmp = this;
        this.setName("EntryPanel" + entry.getName());
        this.setEnabled(true);
        this.setVisible(true);
        this.setPreferredSize(PANEL_SIZE);
        this.setBackground(PANEL_COLOR);

        NameLabel nameLabel = new NameLabel(entry.getName());
        NameLabel pwdLabel = new NameLabel(HIDDEN_STARS);
        NameLabel urlLabel = new NameLabel(HIDDEN_STARS);
        NameLabel commentLabel = new NameLabel(HIDDEN_STARS);

        this.add(nameLabel);
        this.add(pwdLabel);
        this.add(urlLabel);
        this.add(commentLabel);

        PWButton showButton = new PWButton("Show",100,30);
        showButton.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                if(!isShown){
                    pwdLabel.updateText(entry.getPassword());
                    urlLabel.updateText(entry.getUrl());
                    commentLabel.updateText(entry.getComment());
                    tmp.updateUI();
                    showButton.setText("Hide");
                    isShown = true;
                }else{
                    pwdLabel.updateText(HIDDEN_STARS);
                    urlLabel.updateText(HIDDEN_STARS);
                    commentLabel.updateText(HIDDEN_STARS);
                    tmp.updateUI();
                    showButton.setText("Show");
                    isShown = false;
                }
            }
        });

        this.add(showButton);

        this.updateUI();

    }
}
