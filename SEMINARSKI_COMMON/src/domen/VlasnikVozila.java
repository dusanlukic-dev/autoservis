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
public class VlasnikVozila implements ApstraktniDomenskiObjekat{
    private int idVlasnik;
    private String ime;
    private String prezime;
    private String brojTelefona;
    private Mesto mesto;

    public VlasnikVozila() {
    }

    public VlasnikVozila(int idVlasnik, String ime, String prezime, String brojTelefona, Mesto mesto) {
        this.idVlasnik = idVlasnik;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.mesto = mesto;
    }

    public int getIdVlasnik() {
        return idVlasnik;
    }

    public void setIdVlasnik(int idVlasnik) {
        this.idVlasnik = idVlasnik;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getBrojTelefona() {
        return brojTelefona;
    }

    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }

    @Override
    public String toString() {
        return ime+" "+prezime;
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final VlasnikVozila other = (VlasnikVozila) obj;
        return this.idVlasnik == other.idVlasnik;
    }

    @Override
    public String vratiNazivTabele() {
        return "vlasnikvozila";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

        while(rs.next()){
            int id = rs.getInt("idVlasnik");
            String ime = rs.getString("ime");
            String prezime = rs.getString("prezime");
            String telefon = rs.getString("brojTelefona");
            Mesto m=new Mesto();
            int idMesto=rs.getInt("idMesto");
            String naziv=rs.getString("nazivMesta");
            m.setIdMesto(idMesto);
            m.setNazivMesta(naziv);

            VlasnikVozila v = new VlasnikVozila();
            v.setIdVlasnik(id);
            v.setIme(ime);
            v.setPrezime(prezime);
            v.setBrojTelefona(telefon);
            v.setMesto(m);

            lista.add(v);
        }

        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime,prezime,brojTelefona,mesto";
    }

    @Override
    public String vratiVrednostZaUbacivanje() {
        return "'"+ime+"','"+prezime+"','"+brojTelefona+"',"+mesto.getIdMesto();
    }

    @Override
    public String vratiPrimarniKLjuc() {
        return "vlasnikvozila.idVlasnik="+idVlasnik;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='"+ime+"', prezime='"+prezime+"', brojTelefona='"+brojTelefona+"', mesto="+mesto.getIdMesto();
    }
    
    
}
