/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.vlasnici;

import domen.VlasnikVozila;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class UcitajVlasnikeVozilaSO extends ApstraktnaGenerickaOperacija {
    private List<VlasnikVozila> vlasnici;
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        vlasnici=broker.getAll(new VlasnikVozila(), " JOIN mesto ON vlasnikvozila.mesto=mesto.idMesto");
        System.out.println("SO vlasnici: " + vlasnici);
    }

    public List<VlasnikVozila> getVlasnici() {
        return vlasnici;
    }
    
    
}
