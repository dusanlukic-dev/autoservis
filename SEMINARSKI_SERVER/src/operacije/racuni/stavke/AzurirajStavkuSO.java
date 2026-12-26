/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racuni.stavke;

import domen.StavkaRacuna;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class AzurirajStavkuSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        
        if(param==null || !(param instanceof StavkaRacuna)){
            throw new Exception("Sistem ne moze da azurira stavku racuna.");
        }
        StavkaRacuna sr=(StavkaRacuna)param;
        if( sr.getCenaUsluge()<0 ||  sr.getKolicina()<0 || sr.getIdRacun()<0 || sr.getRb()<0){
            throw new Exception("Redni broj, cena usluge, kolicina, samim tim i iznos moraju biti veci od 0.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.edit((StavkaRacuna)param);
    }
    
}
