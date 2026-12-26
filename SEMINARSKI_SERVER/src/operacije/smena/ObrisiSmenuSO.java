/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.smena;

import domen.Smena;
import domen.TipUsluge;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class ObrisiSmenuSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
         if(param==null || !(param instanceof Smena)){
            throw new Exception("Sistem ne moze da nadje smenu.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.delete((Smena)param);
    }
    
}
