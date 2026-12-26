/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.mesta;

import domen.Mesto;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class UcitajMestaSO extends ApstraktnaGenerickaOperacija{
    private List<Mesto> mesta;
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        mesta=broker.getAll(new Mesto(), null);
        System.out.println("SO mesta: "+mesta);
    }

    public List<Mesto> getMesta() {
        return mesta;
    }
    
}
