package de.hass.passwortmanager334;

import de.hass.passwortmanager334.gui.MainWindow;
import de.hass.passwortmanager334.model.Entry;
import de.hass.passwortmanager334.util.Crypter;
import de.hass.passwortmanager334.util.FileManager;
import javafx.application.Application;

import javax.crypto.AEADBadTagException;
import javax.crypto.SecretKey;
import java.util.ArrayList;
import java.util.List;

import static de.hass.passwortmanager334.util.Logger.log;

public class Main{

    private static List<Entry> entryList = new ArrayList<>();
    private static String path;
    private static String pwd;
    public static void main(String[] args)throws Exception {
        log("Starting PasswortManager334");
        System.setProperty("awt.useSystemAAFontSettings","lcd");
        System.setProperty("swing.aatext", "true");
        log("Starting GUI");
        MainWindow mainWindow = new MainWindow();
    }

    public static boolean loadEntriesFromFile(String path, String pwdInput){
        Main.path = path;
        Main.pwd = pwdInput;
        if(!FileManager.checkForExits(path)){
            return true;
        }
        byte[] fileString = FileManager.readFile(path);
        if(fileString.length != 0){
            try{
                SecretKey key = Crypter.getKeyFromPassword(pwdInput,"123");
                String decryptetString = Crypter.decrypt(fileString,key);
                List<Entry> tmpList =  Entry.fromJsonToList(decryptetString);
                setEntryList(tmpList);
                return true;
            }catch (AEADBadTagException tagException){
                log("Das Passwort ist falsch oder ist wurde die falsche Datei ausgewählt");
                return false;
            }
            catch (Exception e){
                log(e.getMessage());
                return false;
            }
        }else{
            log("Die Datei war leer oder es lag ein Fehler vor");
            return true;
        }
    }


    public static void exitProgramm(){
        if(safeEntries()){
            log("Das Programm wird beendet");
            System.exit(1);
        }else{
            log("Die Einträge konnten nicht gespeichert werden, das Programm wird nicht beendet");
        }

    }

    public static boolean safeEntries(){
        //Save all entries to file
        try{
            String entryString = Entry.toJsonList(entryList);
            SecretKey key = Crypter.getKeyFromPassword(pwd,"123");
            byte[] encryptString = Crypter.encrypt(entryString,key);
            FileManager.writeFile(path,encryptString);
            return true;
        }catch (Exception e){
            log(e.getMessage());
            return false;
        }
    }


    public static List<Entry> getEntryList() {
        return entryList;
    }

    public static void setEntryList(List<Entry> entryList) {
        Main.entryList = entryList;
    }

    public static void addEntryToList(Entry entry){
        Main.entryList.add(entry);
    }
}
