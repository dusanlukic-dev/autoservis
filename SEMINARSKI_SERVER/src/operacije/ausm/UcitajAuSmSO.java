/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.ausm;

import domen.Automehanicar;
import domen.AutomehanicarSmena;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class UcitajAuSmSO extends ApstraktnaGenerickaOperacija{
    private List<AutomehanicarSmena> listaAuSm;
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        String uslov=" JOIN automehanicar ON automehanicarsmena.automehanicar=automehanicar.idAutomehanicar\n" +
" JOIN smena ON automehanicarsmena.smena=smena.idSmena";
        listaAuSm=broker.getAll(new AutomehanicarSmena(), uslov);
        System.out.println("SO automehanicari: "+listaAuSm);
    }

    public List<AutomehanicarSmena> getListaAuSm() {
        return listaAuSm;
    }

    
    
    
}
