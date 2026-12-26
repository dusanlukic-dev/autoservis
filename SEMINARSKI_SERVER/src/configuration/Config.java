/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configuration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author PC
 */
public class Config {
    private static Config instance;
    private Properties properties;

    private Config() {
        properties=new Properties();
        try {
            properties.load(new FileInputStream("config/config.properties"));
        } catch (IOException ex) {
            ex.printStackTrace();
            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static Config getInstance(){
        if(instance==null){
            instance=new Config();
        }
        return instance;
    }

    public String getProperty(String key){
        return properties.getProperty(key, "N/A");
    }
    
    public void setProperty(String key, String value){
        properties.setProperty(key, value);
    }
    
    public void sacuvaj(){
        try {
            properties.store(new FileOutputStream("config/config.properties"), null);
        } catch (IOException ex) {
            ex.printStackTrace();
            Logger.getLogger(Config.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
}
