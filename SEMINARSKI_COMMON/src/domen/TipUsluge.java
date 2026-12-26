/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PC
 */
public class TipUsluge implements ApstraktniDomenskiObjekat{
    private int idTipUsluge;
    private String nazivUsluge;
    private double cena;

    public TipUsluge() {
    }

    public TipUsluge(int idTipUsluge, String nazivUsluge, double cena) {
        this.idTipUsluge = idTipUsluge;
        this.nazivUsluge = nazivUsluge;
        this.cena = cena;
    }

    public int getIdTipUsluge() {
        return idTipUsluge;
    }

    public void setIdTipUsluge(int idTipUsluge) {
        this.idTipUsluge = idTipUsluge;
    }

    public String getNazivUsluge() {
        return nazivUsluge;
    }

    public void setNazivUsluge(String nazivUsluge) {
        this.nazivUsluge = nazivUsluge;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    @Override
    public String toString() {
        return nazivUsluge;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TipUsluge other = (TipUsluge) obj;
        return this.idTipUsluge == other.idTipUsluge;
    }

    @Override
    public String vratiNazivTabele() {
        return "tipusluge";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new ArrayList<>();
        while(rs.next()){
            int id=rs.getInt("tipusluge.idTipUsluge");
            String naziv=rs.getString("tipusluge.nazivUsluge");
            double cena=rs.getDouble("tipusluge.cena");
            TipUsluge tu=new TipUsluge(id, naziv, cena);
            lista.add(tu);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "nazivUsluge,cena";
    }

    @Override
    public String vratiVrednostZaUbacivanje() {
        return "'"+nazivUsluge+"',"+cena;
    }

    @Override
    public String vratiPrimarniKLjuc() {
        return "tipusluge.idTipUsluge="+idTipUsluge;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "nazivUsluge='"+nazivUsluge+"', cena="+cena;
    }
    
    
}
