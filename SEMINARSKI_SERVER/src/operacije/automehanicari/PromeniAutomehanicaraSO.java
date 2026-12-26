/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.automehanicari;

import domen.Automehanicar;
import java.time.LocalDate;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class PromeniAutomehanicaraSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
         if(param==null || !(param instanceof Automehanicar)){
            throw new Exception("Sistem ne moze da kreira vlasnika vozila.");
        }
        Automehanicar a=(Automehanicar) param;
        if(a.getIme()==null || a.getIme().isEmpty()){
            throw new Exception("Ime ne sme da bude null niti prazan string.");
        }
        if(a.getPrezime()==null || a.getPrezime().isEmpty()){
            throw new Exception("Prezime ne sme da bude null niti prazan string.");
        }
        if(a.getBrojTelefona()==null || a.getBrojTelefona().length()<9 || a.getBrojTelefona().length()>14
                || !a.getBrojTelefona().matches("\\d+") ){
            throw new Exception("Broj telefona mora imati izmedju 9 i 14 brojeva i mora sadrzati samo brojeve.");
        }
        if(a.getEmail() == null || a.getEmail().isEmpty() ||
            !a.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")){
            throw new Exception("Email nije u dobrom formatu.");
        }
        if(a.getDatumZaposlenja() == null){
            throw new Exception("Datum zaposlenja ne sme biti null.");
        }
        if(a.getDatumZaposlenja().isAfter(LocalDate.now())){
            throw new Exception("Datum zaposlenja ne sme biti posle danasnjeg datuma.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.edit((Automehanicar)param);
    }
    
}
