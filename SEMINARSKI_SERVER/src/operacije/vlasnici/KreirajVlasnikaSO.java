/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.vlasnici;

import domen.VlasnikVozila;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class KreirajVlasnikaSO extends ApstraktnaGenerickaOperacija{
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof VlasnikVozila)){
            throw new Exception("Sistem ne moze da kreira vlasnika vozila.");
        }
        VlasnikVozila v=(VlasnikVozila) param;
        if(v.getIme()==null || v.getIme().isEmpty()){
            throw new Exception("Ime ne sme da bude null niti prazan string.");
        }
        if(v.getPrezime()==null || v.getPrezime().isEmpty()){
            throw new Exception("Prezime ne sme da bude null niti prazan string.");
        }
        if(v.getBrojTelefona()==null || v.getBrojTelefona().length()<9 || v.getBrojTelefona().length()>14
                || !v.getBrojTelefona().matches("\\d+") ){
            throw new Exception("Broj telefona mora imati izmedju 9 i 14 brojeva i mora sadrzati samo brojeve.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((VlasnikVozila)param);
    }
    
}
