/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.ausm;

import domen.AutomehanicarSmena;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class KreirajAuSmSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof AutomehanicarSmena)){
            throw new Exception("Sistem ne moze da kreira smenu za automehanicara.");
        }
        AutomehanicarSmena as = (AutomehanicarSmena) param;
        if (as.getDatumSmene() == null) {
            throw new Exception("Datum smene ne sme biti null.");
        }
        if (as.getAutomehanicar() == null) {
            throw new Exception("Automehanicar mora biti definisan.");
        }
        if (as.getDatumSmene().isBefore(as.getAutomehanicar().getDatumZaposlenja())) {
            throw new Exception("Datum smene ne moze biti pre datuma zaposlenja automehanicara.");
        }
        if (as.getSmena() == null) {
            throw new Exception("Smena mora biti definisana.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((AutomehanicarSmena)param);
    }
    
}
