/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racuni.stavke;

import domen.Racun;
import domen.StavkaRacuna;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class ObrisiStavkuSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof StavkaRacuna)){
            throw new Exception("Sistem ne moze da obrise stavku racuna.");
        }
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.delete((StavkaRacuna)param);
    }
    
}
