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
public class UbaciSmenuSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        Smena s=(Smena)param;
        if (s.getNazivSmena()== null || s.getNazivSmena().trim().isEmpty()) {
        throw new Exception("Naziv smene ne sme biti null niti prazan.");
        }

        if ((Double)s.getSatnica()== null) {
            throw new Exception("Satnica smene ne sme biti null.");
        }

        if (s.getSatnica() < 0) {
            throw new Exception("Satnica smene ne sme biti manja od 0.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((Smena)param);
    }
    
}
