/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racuni.stavke;

import domen.Racun;
import domen.StavkaRacuna;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class UcitajStavkeSO extends ApstraktnaGenerickaOperacija{
    private List<StavkaRacuna> stavke;
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        String uslov=" JOIN tipusluge ON stavkaracuna.tipUsluge=tipusluge.idTipUsluge "
                + "WHERE racun="+(int)param;
        stavke=broker.getAll(new StavkaRacuna(), uslov);
        System.out.println("SO stavke: " + stavke);
    }

    public List<StavkaRacuna> getStavke() {
        return stavke;
    }

    
    
}
