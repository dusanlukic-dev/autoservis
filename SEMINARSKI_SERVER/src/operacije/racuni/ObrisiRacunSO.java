/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racuni;

import domen.Racun;
import domen.StavkaRacuna;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class ObrisiRacunSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        Racun r = (Racun) param;
        if (r == null)
            throw new Exception("Nevalidan racun.");
        String status = r.getStatus().toLowerCase();
        if (status.equals("storniran") || status.equals("obradjen"))
            throw new Exception("Ne moze se obrisati racun sa statusom storniran ili obradjen.");
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Racun r=(Racun) param;
        List<StavkaRacuna> stavke=r.getStavke();
        for(StavkaRacuna sr:stavke){
            sr.setIdRacun(r.getIdRacun());
            broker.delete(sr);
        }
        broker.delete(r);
    }

    
}
