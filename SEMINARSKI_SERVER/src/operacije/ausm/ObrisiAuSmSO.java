/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.ausm;

import domen.Automehanicar;
import domen.AutomehanicarSmena;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class ObrisiAuSmSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof AutomehanicarSmena)){
            throw new Exception("Sistem ne moze da nadje automehanicara.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.delete((AutomehanicarSmena)param);
    }
    
}
