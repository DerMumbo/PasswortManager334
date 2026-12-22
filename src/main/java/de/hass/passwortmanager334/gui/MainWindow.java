package de.hass.passwortmanager334.gui;

import de.hass.passwortmanager334.Main;
import de.hass.passwortmanager334.gui.element.*;
import de.hass.passwortmanager334.model.Entry;
import de.hass.passwortmanager334.util.FileManager;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Arrays;
import java.util.stream.Collectors;

import static de.hass.passwortmanager334.util.Logger.log;

public class MainWindow {

    private static final Dimension MINIMUM_SIZE = new Dimension(1000,800);
    private static final Dimension FILES_ELECTION_LABEL_SIZE = new Dimension(300,30);
    private static final Color FRAME_BACKGROUND_COLOR = Color.gray;
    private static final Color PANEL_BACKGROUND_COLOR = Color.darkGray;
    private static final Dimension PANEL_SIZE = new Dimension(400,550);

    private final JFrame FRAME = new JFrame();
    private final JPanel PANEL = new JPanel();
    private boolean doDelete = false;
    private final int entryLimit = 13;
    public MainWindow(){
        FRAME.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        FRAME.setVisible(true);
        FRAME.setEnabled(true);
        FRAME.setTitle("PasswortManager334");
        FRAME.setIconImage(null);
        FRAME.setPreferredSize(MINIMUM_SIZE);
        FRAME.setResizable(false);

        FRAME.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                Main.exitProgramm();
            }
        });

        FRAME.pack();

        initFileSelection();
    }

    private void initFileSelection(){
        JPanel filePanel = new JPanel();
        filePanel.setName("filePanel");
        filePanel.setBackground(PANEL_BACKGROUND_COLOR);
        EmptySpacePanel emptySpacePanel = new EmptySpacePanel(300,200,PANEL_BACKGROUND_COLOR);
        JLabel iconLabel = new JLabel(FileManager.loadImageFromRessources("PW334Logo.png"));
        iconLabel.setPreferredSize(new Dimension(300,195)) ;
        emptySpacePanel.add(iconLabel);
        emptySpacePanel.updateUI();
        FileSelectionLabel fileLabel = new FileSelectionLabel("Datei:",300,50);
        TextInputField fileField = new TextInputField();
        fileField.setPreferredSize(FILES_ELECTION_LABEL_SIZE);

        FileSelectionLabel pwdLabel = new FileSelectionLabel("Passwort:",300,50);
        TextInputField pwdField = new TextInputField();
        pwdField.setPreferredSize(FILES_ELECTION_LABEL_SIZE);

        PWButton confirmButton = new PWButton("Bestätigen",200,50);
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                boolean success = Main.loadEntriesFromFile(fileField.getText(), pwdField.getText());
                if(success){
                    initMainContent();
                }else{
                    JLabel errorLabel = new JLabel();
                    errorLabel.setName("errorLabel");
                    errorLabel.setText("Es wurde das falsche Passwort eingegeben oder die falsche Datei wurde ausgewählt");
                    errorLabel.setVisible(true);
                    errorLabel.setEnabled(true);
                    errorLabel.setBackground(Color.red);
                    errorLabel.setPreferredSize(new Dimension(200,30));
                    filePanel.add(errorLabel);
                    filePanel.updateUI();
                }

            }
        });

        filePanel.add(emptySpacePanel);
        filePanel.add(fileLabel);
        filePanel.add(fileField);
        filePanel.add(pwdLabel);
        filePanel.add(pwdField);
        filePanel.add(confirmButton);
        filePanel.setPreferredSize(PANEL_SIZE);
        filePanel.updateUI();
        JPanel backPanel = new JPanel();
        backPanel.add(filePanel);
        backPanel.setBackground(FRAME_BACKGROUND_COLOR);
        FRAME.setContentPane(backPanel);
        FRAME.pack();
    }

    private void initMainContent(){
        FRAME.setContentPane(PANEL);
        PANEL.setName("MainPANEL");
        PANEL.setBackground(FRAME_BACKGROUND_COLOR);
        addEntriesToMainPanel(false);
        addButtonsToMainPanel();

        FRAME.setContentPane(PANEL);
        FRAME.pack();
        PANEL.getGraphics().drawImage(FileManager.loadImageFromRessources("PW334Background.png").getImage(),0,0,null);
    }

    private void addEntriesToMainPanel(boolean withDelete){
        List<Entry> entries = Main.getEntryList();
        if(withDelete){
            entries.forEach(entry -> {
                EntryPanel entryPanel = new EntryPanel(entry,PANEL);
                PWButton deleteButton = new PWButton("X",50,30);
                deleteButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent actionEvent) {
                        log("Löschen von Eintrag " + entry.getName());
                        PANEL.remove(entryPanel);
                        PANEL.updateUI();
                        Main.getEntryList().remove(entry);
                    }
                });
                entryPanel.add(deleteButton);
                entryPanel.updateUI();
                PANEL.add(entryPanel);
            });
        }else{
            entries.forEach(entry -> {
                PANEL.add(new EntryPanel(entry,PANEL));
            });
        }
        PANEL.updateUI();
    }

    private void addButtonsToMainPanel(){
        PWButton addEntryButton = new PWButton("Neu",200,30);
        addEntryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {

                if(Main.getEntryList().size() <= entryLimit){
                    Arrays.stream(PANEL.getComponents()).forEach(component -> {
                        component.setVisible(false);
                        component.setEnabled(false);
                    });
                    PANEL.updateUI();

                    JPanel newPanel = new JPanel();
                    newPanel.setName("newPanel");
                    newPanel.setPreferredSize(PANEL_SIZE);
                    newPanel.setBackground(PANEL_BACKGROUND_COLOR);
                    NameLabel nameLabel = new NameLabel("Name:");
                    NameLabel pwdLabel = new NameLabel("Passwort:");
                    NameLabel urlLabel = new NameLabel("Url:");
                    NameLabel commentLabel = new NameLabel("Kommentar:");

                    TextInputField nameField = new TextInputField();
                    TextInputField pwdField = new TextInputField();
                    TextInputField urlField = new TextInputField();
                    TextInputField commentField = new TextInputField();

                    PWButton confirmButton = new PWButton("Bestätigen",200,30);
                    confirmButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            Entry entry = new Entry(nameField.getText(),
                                    pwdField.getText(),
                                    urlField.getText(),
                                    commentField.getText());

                            newPanel.setEnabled(false);
                            newPanel.setVisible(false);

                            PANEL.remove(newPanel);
                            PANEL.updateUI();
                            Main.addEntryToList(entry);
                            log(Main.getEntryList().toString());
                            addEntriesToMainPanel(false);
                            addButtonsToMainPanel();
                        }
                    });
                    PWButton abortButton = new PWButton("Abbruch",200,30);
                    abortButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            newPanel.setEnabled(false);
                            newPanel.setVisible(false);
                            PANEL.remove(newPanel);
                            PANEL.updateUI();
                            addEntriesToMainPanel(false);
                            addButtonsToMainPanel();
                        }
                    });


                    newPanel.add(nameLabel);
                    newPanel.add(nameField);
                    newPanel.add(pwdLabel);
                    newPanel.add(pwdField);
                    newPanel.add(urlLabel);
                    newPanel.add(urlField);
                    newPanel.add(commentLabel);
                    newPanel.add(commentField);
                    newPanel.add(confirmButton);
                    newPanel.add(abortButton);
                    newPanel.updateUI();
                    PANEL.add(newPanel);
                    PANEL.updateUI();
                }
            }
        });

        PWButton deleteEntryButton = new PWButton("Löschen",200,30);
        deleteEntryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                PANEL.removeAll();
                if(!doDelete){
                    addEntriesToMainPanel(true);
                    addButtonsToMainPanel();
                    doDelete = true;
                }else{
                    addEntriesToMainPanel(false);
                    addButtonsToMainPanel();
                    doDelete = false;
                }
                PANEL.updateUI();
            }
        });

        PWButton exitButton = new PWButton("Exit",200,30);
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                Main.exitProgramm();
            }
        });


        PANEL.add(addEntryButton);
        PANEL.add(deleteEntryButton);
        PANEL.add(exitButton);

        PANEL.updateUI();
    }
}
