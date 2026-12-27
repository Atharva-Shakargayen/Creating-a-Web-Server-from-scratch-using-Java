package org.Main.WebServer.config;

/*
    here we have our config methods
 */

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import org.Main.WebServer.util.Json;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ConfigurationManager {

    private static ConfigurationManager myConfigurationManger;
    private static Configuration myCurrentConfiguration;

    private ConfigurationManager(){

    };

    public static ConfigurationManager getInstance(){
        if(myConfigurationManger == null)
            myConfigurationManger = new ConfigurationManager();
        return myConfigurationManger;
    }

    /*
    used to load the config file via path (might encounter some exceptions in path)
     */

    public void loadConfigurationFile(String path){
        FileReader fr = null;
        try{
            fr = new FileReader(path);
        }catch(FileNotFoundException e){
            throw new HttpConfigurationException(e);
        }
        StringBuffer sb = new StringBuffer();
        int i;
        try{
            while( (i = fr.read()) != -1){
                sb.append((char) i);
            }
        }catch(IOException e){
            throw new HttpConfigurationException(e);
        }
        JsonNode conf = null;
        try {
            conf = Json.parse(sb.toString());
        }catch(IOException e){
            throw new HttpConfigurationException("Error parsing the configuration file ",e);
        }
        try{
            myCurrentConfiguration = Json.fromJson(conf, Configuration.class);
        }catch(JsonProcessingException e){
            throw new HttpConfigurationException("Error parsing the configuration file, Internal ",e);
        }

    }

    /*
    getting current loaded configuration
     */

    public Configuration getCurrentConfiguration(){
        if(myCurrentConfiguration == null){
            throw new HttpConfigurationException("***********No current configuration set**********");
        }
        return myCurrentConfiguration;
    }


}
