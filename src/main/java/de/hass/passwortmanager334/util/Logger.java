package de.hass.passwortmanager334.util;

import java.time.LocalDateTime;

public class Logger {

    public static void log(String logText){
        String currentTimestamp = LocalDateTime.now().toString();
        System.out.println(currentTimestamp + " -- " + logText);
    }
}
