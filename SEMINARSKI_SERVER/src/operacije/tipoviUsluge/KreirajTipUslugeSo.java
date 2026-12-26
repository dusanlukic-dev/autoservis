/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.tipoviUsluge;

import domen.Automehanicar;
import domen.TipUsluge;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class KreirajTipUslugeSo extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        TipUsluge tu=(TipUsluge)param;
        if (tu.getNazivUsluge() == null || tu.getNazivUsluge().trim().isEmpty()) {
        throw new Exception("Naziv tipa usluge ne sme biti null niti prazan.");
        }

        if ((Double)tu.getCena() == null) {
            throw new Exception("Cena tipa usluge ne sme biti null.");
        }

        if (tu.getCena() < 0) {
            throw new Exception("Cena tipa usluge ne sme biti manja od 0.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((TipUsluge)param);
    }
    
}
