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
public class Smena implements ApstraktniDomenskiObjekat{
    private int idSmena;
    private String nazivSmene;
    private double satnica;

    public Smena() {
    }

    public Smena(int idSmena, String nazivSmene, double satnica) {
        this.idSmena = idSmena;
        this.nazivSmene = nazivSmene;
        this.satnica = satnica;
    }

    public int getIdSmena() {
        return idSmena;
    }

    public void setIdSmena(int idSmena) {
        this.idSmena = idSmena;
    }

    public String getNazivSmena() {
        return nazivSmene;
    }

    public void setNazivSmena(String nazivSmene) {
        this.nazivSmene = nazivSmene;
    }

    public double getSatnica() {
        return satnica;
    }

    public void setSatnica(double satnica) {
        this.satnica = satnica;
    }

    @Override
    public String toString() {
        return nazivSmene;
    }

    @Override
    public int hashCode() {
        int hash = 3;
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
        final Smena other = (Smena) obj;
        return this.idSmena == other.idSmena;
    }

    @Override
    public String vratiNazivTabele() {
        return "smena";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new ArrayList<>();
        while(rs.next()){
            int id=rs.getInt("smena.idSmena");
            String naziv=rs.getString("smena.nazivSmene");
            int sat=rs.getInt("smena.satnica");
            Smena s=new Smena(id, naziv, sat);
            lista.add(s);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "nazivSmene,satnica";
    }

    @Override
    public String vratiVrednostZaUbacivanje() {
        return "'"+nazivSmene+"',"+satnica;
    }

    @Override
    public String vratiPrimarniKLjuc() {
        return "smena.idSmena="+idSmena;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "nazivSmene='"+nazivSmene+"', satnica="+satnica;
    }
    
    
}
