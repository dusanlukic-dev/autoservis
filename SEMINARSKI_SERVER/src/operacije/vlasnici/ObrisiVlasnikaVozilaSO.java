/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.vlasnici;

import domen.VlasnikVozila;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class ObrisiVlasnikaVozilaSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof VlasnikVozila)){
            throw new Exception("Sistem ne moze da nadje vlasnika vozila.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.delete((VlasnikVozila)param);
    }
    
}
