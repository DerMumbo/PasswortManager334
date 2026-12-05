package de.hass.passwortmanager334.model;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

import static de.hass.passwortmanager334.util.Logger.log;

public class Entry {

    public Entry(){};

    public Entry(String name,String password,String url, String comment){
        this.name = name;
        this.password = password;
        this.url = url;
        this.comment = comment;
    }

    private String name;
    private String password;
    private String url;
    private String comment;

    public String toJson(){
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return  objectMapper.writeValueAsString(this);
        }catch (Exception e){
            log("could not map Entry to JSON for " + getName());
            return "";
        }
    }

    public static Entry createEntryFromJson(String json){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(json,Entry.class);
        }catch (Exception e){
            log("could not create Entry from Json");
            return null;
        }
    }

    public static String toJsonList(List<Entry> list){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(list);
        }catch (Exception e){
            log("could not create Json-list");
            return "";
        }
    }

    public static List<Entry> fromJsonToList(String json){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            List<Entry>  tmpList = objectMapper.readValue(json, new TypeReference<>() {
            });
            return tmpList;
        }catch (Exception e){
            log("could not create list from json");
            return List.of();
        }
    }

    public String toString(){
        return String.format("Entry[name=%S;password=%S;url=%S;comment=%S]",getName(),getPassword(),getUrl(),getComment());
    }

    public String getName(){
        return this.name;
    }
    public String getPassword(){
        return this.password;
    }
    public String getUrl(){
        return this.url;
    }
    public String getComment(){
        return this.comment;
    }
}
