/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.mesta;

import domen.Automehanicar;
import domen.Mesto;
import java.time.LocalDate;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class KreirajMestoSo extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof Mesto)){
            throw new Exception("Sistem ne moze da kreira mesto.");
        }
        Mesto m=(Mesto) param;
        if(m.getNazivMesta()==null || m.getNazivMesta().isEmpty()){
            throw new Exception("Naziv mesta ne sme da bude null niti prazan string.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((Mesto)param);
    }
    
}
