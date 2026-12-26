/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author PC
 */
public class DbConnectionFactory {
    private static DbConnectionFactory instance;
    private Connection connection;

    private DbConnectionFactory() {
        
        try {
            if(connection==null || connection.isClosed()){
                String url=configuration.Config.getInstance().getProperty("url");
                String username=configuration.Config.getInstance().getProperty("username");
                String password=configuration.Config.getInstance().getProperty("password");
                connection=DriverManager.getConnection(url, username, password);
                connection.setAutoCommit(false);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(DbConnectionFactory.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static DbConnectionFactory getInstance(){
        if(instance==null){
            instance=new DbConnectionFactory();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
    
    
}
