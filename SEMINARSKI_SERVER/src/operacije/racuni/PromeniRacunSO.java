/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racuni;

import domen.ApstraktniDomenskiObjekat;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class PromeniRacunSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Racun)){
            throw new Exception("Sistem ne moze da zapamti racun jer parametar nije validan.");
        }
        Racun r = (Racun) param;
        if(r.getDatumIzdavanja() == null){
            throw new Exception("Datum izdavanja ne sme biti null.");
        }
        if(r.getUkupanIznos() < 0){
            throw new Exception("Iznos ne sme biti manji od 0.");
        }
        String status = r.getStatus();
        if(status == null || status.isEmpty() || (!status.equalsIgnoreCase("aktivan") && !status.equalsIgnoreCase("storniran"))){
            throw new Exception("Status racuna mora biti aktivan ili storniran.");
        }
//        String uslov = " WHERE idRacun=" + r.getIdRacun();
//        List<ApstraktniDomenskiObjekat> lista = broker.getAll(new Racun(), uslov);
//
//        Racun stari = (Racun) lista.get(0);
//
//        String stariStatus = stari.getStatus().toLowerCase();
//        String noviStatus = r.getStatus().toLowerCase();
//
//        // 1️⃣ ako je vec storniran
//        if(stariStatus.equals("storniran")){
//            throw new Exception("Racun koji je storniran ne moze da se menja.");
//        }
//        // 2️⃣ ako je obradjen
//        if(stariStatus.equals("obradjen") && !noviStatus.equals("storniran")){
//            throw new Exception("Obradjen racun moze samo da se stornira.");
//        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Racun r=(Racun) param;
        String uslov=" JOIN tipusluge ON stavkaracuna.tipUsluge=tipusluge.idTipUsluge "
                + "WHERE racun="+r.getIdRacun();
        
//        System.out.println("ID RACUNA: " + r.getIdRacun());
//        System.out.println("STATUS: " + r.getStatus());
//        System.out.println("DATUM: " + r.getDatumIzdavanja());
        broker.edit(r);
        //prvo treba obrisati stare stavke datog racuna pa ih onda opet ucitati azurirane/nove stavke
        List<StavkaRacuna> stareStavke=broker.getAll(new StavkaRacuna(), uslov);
        for(StavkaRacuna sr:stareStavke){
            broker.delete(sr);
        }
        List<StavkaRacuna> stavke=r.getStavke();
        for(StavkaRacuna sr:stavke){
            sr.setIdRacun(r.getIdRacun());
            broker.add(sr);
        }
    }
    
}
