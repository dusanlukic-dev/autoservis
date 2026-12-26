/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.tipoviUsluge;

import domen.Automehanicar;
import domen.TipUsluge;
import java.util.ArrayList;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class UcitajTipoveUslugeSO extends ApstraktnaGenerickaOperacija{
    List<TipUsluge> tipoviUsluge=new ArrayList<>();
    @Override
    protected void preduslovi(Object param) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        tipoviUsluge=broker.getAll(new TipUsluge(), null);
        System.out.println("SO tipovi usluga: "+tipoviUsluge);
    }

    public List<TipUsluge> getTipoviUsluge() {
        return tipoviUsluge;
    }
    
}
