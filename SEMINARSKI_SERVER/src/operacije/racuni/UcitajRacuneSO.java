/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racuni;

import domen.Racun;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author PC
 */
public class UcitajRacuneSO extends ApstraktnaGenerickaOperacija{
    private List<Racun> racuni;
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        String uslov=" JOIN automehanicar ON racun.automehanicar = automehanicar.idAutomehanicar\n" +
"JOIN vlasnikvozila ON racun.vlasnikVozila = vlasnikvozila.idVlasnik\n" +
"JOIN mesto ON vlasnikvozila.mesto=mesto.idMesto";
        racuni=broker.getAll(new Racun(), uslov);
        System.out.println("SO racuni: " + racuni);
    }

    public List<Racun> getRacuni() {
        return racuni;
    }
    
    
}
