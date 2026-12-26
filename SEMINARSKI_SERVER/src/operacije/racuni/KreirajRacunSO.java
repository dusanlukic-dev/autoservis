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
public class KreirajRacunSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Racun))
            throw new Exception("Nevalidan racun.");
        Racun r = (Racun) param;
        if (r.getDatumIzdavanja() == null)
            throw new Exception("Datum izdavanja ne sme biti null.");
        if (!"aktivan".equalsIgnoreCase(r.getStatus()))
            throw new Exception("Status racuna mora biti AKTIVAN pri kreiranju.");
        if (r.getUkupanIznos() < 0)
            throw new Exception("Iznos ne sme biti manji od 0.");
        if (r.getStavke() == null)
            throw new Exception("Lista stavki ne sme biti null.");
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Racun r=(Racun) param;
        int idRacun=broker.addReturnKey((Racun)param);
        List<StavkaRacuna> stavke=r.getStavke();
        for(StavkaRacuna sr:stavke){
            sr.setIdRacun(idRacun);
            broker.add(sr);
        }
    }
    
}
