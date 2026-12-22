package de.hass.passwortmanager334.util;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.*;

import static de.hass.passwortmanager334.util.Logger.log;

public class FileManager {

    private static final String PATH_PREFIX = "/de/hass/passwortmanager334/";

    public static void writeFile(String path, byte[] content){
        try{
            File file = new File(path);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(content);
            fileOutputStream.close();
        }catch (Exception e){
            log("Could not write file " + path);
        }
    }


    public static byte[] readFile(String path){
        try{
            if(!checkForExits(path)){
                throw new Exception("could not read file!");
            }
            File file = new File(path);
            FileInputStream fileInputStream = new FileInputStream(file);
            return fileInputStream.readAllBytes();

        }catch (Exception e){
            log("something went wrong reading file " + path);
            return new byte[]{};

        }
    }


    public static boolean checkForExits(String path){
        log("Checking for file " + path);
        File file = new File(path);
        if(file.exists()){
            log("file exists!");
            return true;
        }else{
            log("file doesnt exists!");
            return false;
        }
    }

    public static ImageIcon loadImageFromRessources(String name){
        try{
            ImageIcon background = new ImageIcon(FileManager.class.getResource(PATH_PREFIX + name));
            return background;
        }catch (Exception e){
            log(e.getLocalizedMessage());
            log("Konnte Bild nicht finden: " + name);
            return new ImageIcon();
        }

    }
}
