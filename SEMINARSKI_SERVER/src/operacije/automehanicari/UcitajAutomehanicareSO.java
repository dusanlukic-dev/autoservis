/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.automehanicari;

import domen.Automehanicar;
import java.util.ArrayList;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class UcitajAutomehanicareSO extends ApstraktnaGenerickaOperacija{
    List<Automehanicar> automehanicari=new ArrayList<>();
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        automehanicari=broker.getAll(new Automehanicar(), null);
        System.out.println("SO automehanicari: "+automehanicari);
    }

    public List<Automehanicar> getAutomehanicari() {
        return automehanicari;
    }
    
}
