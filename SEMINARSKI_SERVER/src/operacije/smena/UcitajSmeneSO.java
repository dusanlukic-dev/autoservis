/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.smena;

import domen.Smena;
import domen.TipUsluge;
import java.util.ArrayList;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class UcitajSmeneSO extends ApstraktnaGenerickaOperacija{
    List<Smena> smene=new ArrayList<>();
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        smene=broker.getAll(new Smena(), null);
        System.out.println("SO smene: "+smene);
    }

    public List<Smena> getSmene() {
        return smene;
    }
    
    
}
