/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.login;

import domen.Automehanicar;
import domen.VlasnikVozila;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class LoginOperacija extends ApstraktnaGenerickaOperacija {
    Automehanicar automehanicar;

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof Automehanicar)){
            throw new Exception("Korisnicko ime i sifra nisu ispravni.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        List<Automehanicar> sviAutomehanicari=broker.getAll((Automehanicar)param, null);
        System.out.println("KLASA LoginOperacija SO: "+sviAutomehanicari);
        
        for(Automehanicar a: sviAutomehanicari){
            if(a.equals((Automehanicar)param)){
                automehanicar = a;
                return;
            }
        }
        automehanicar=null;
    }

    public Automehanicar getAutomehanicar() {
        return automehanicar;
    }
    
    
}
