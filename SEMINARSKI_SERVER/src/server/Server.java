/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author PC
 */
public class Server extends Thread{
    boolean kraj=false;
    ServerSocket serverSocket;
    List<ClientHandler> klijenti;

    public Server() {
        klijenti=new ArrayList<>();
    }

    @Override
    public void run() {
        try {
            serverSocket=new ServerSocket(9999);
            while(!kraj){
                Socket socket=serverSocket.accept();
                System.out.println("Klijent je povezan...");
                ClientHandler ch=new ClientHandler(socket);
                klijenti.add(ch);
                ch.start();

            }
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    
    
    public void pokreniServer() throws IOException{
        serverSocket=new ServerSocket(9999);
        while(!kraj){
            Socket socket=serverSocket.accept();
            System.out.println("Klijent je povezan...");
            ClientHandler ch=new ClientHandler(socket);
            klijenti.add(ch);
            ch.start();
            
        }
    }
    
    public void zaustaviServer(){
        kraj=true;
        try {
            for(ClientHandler klijent:klijenti){
                klijent.prekiniNit();
            }
            serverSocket.close();
        } catch (IOException ex) {
            ex.printStackTrace();
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
