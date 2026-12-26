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
public class StavkaRacuna implements ApstraktniDomenskiObjekat{
    private int rb;
    private int idRacun;
    private int kolicina;
    private double cenaUsluge;
    private TipUsluge tipUsluge;

    public StavkaRacuna() {
    }

    public StavkaRacuna(int rb, int idRacun, int kolicina, double cenaUsluge, TipUsluge tipUsluge) {
        this.rb = rb;
        this.idRacun = idRacun;
        this.kolicina = kolicina;
        this.cenaUsluge = cenaUsluge;
        this.tipUsluge = tipUsluge;
    }

    public double getIznos(){
        return cenaUsluge*kolicina;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public int getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(int idRacun) {
        this.idRacun = idRacun;
    }

    

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getCenaUsluge() {
        return cenaUsluge;
    }

    public void setCenaUsluge(double cenaUsluge) {
        this.cenaUsluge = cenaUsluge;
    }

    public TipUsluge getTipUsluge() {
        return tipUsluge;
    }

    public void setTipUsluge(TipUsluge tipUsluge) {
        this.tipUsluge = tipUsluge;
    }

    @Override
    public String toString() {
        return "StavkaRacuna{" + "rb=" + rb + ", idRacun=" + idRacun + ", kolicina=" + kolicina + ", cenaUsluge=" + cenaUsluge + ", tipUsluge=" + tipUsluge + '}';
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
        final StavkaRacuna other = (StavkaRacuna) obj;
        if (this.rb != other.rb) {
            return false;
        }
        return this.idRacun == other.idRacun;
    }

    

    @Override
    public String vratiNazivTabele() {
        return "stavkaracuna";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new ArrayList<>();
        while(rs.next()){
            StavkaRacuna stavka=new StavkaRacuna();
            stavka.setRb(rs.getInt("rb"));
            stavka.setCenaUsluge(rs.getDouble("stavkaracuna.cenaUsluge"));
            stavka.setKolicina(rs.getInt("kolicina"));
            stavka.setIdRacun(rs.getInt("racun"));
            
            
            TipUsluge tu=new TipUsluge();
            tu.setIdTipUsluge(rs.getInt("idTipUsluge"));
            tu.setNazivUsluge(rs.getString("nazivUsluge"));
            tu.setCena(rs.getDouble("tipusluge.cena"));
            stavka.setTipUsluge(tu);
            lista.add(stavka);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "rb,racun,kolicina,cenaUsluge,tipUsluge";
    }

    @Override
    public String vratiVrednostZaUbacivanje() {
        return rb+","+idRacun+","+kolicina+","+cenaUsluge+","+tipUsluge.getIdTipUsluge();
    }

    @Override
    public String vratiPrimarniKLjuc() {
        return "rb="+rb+" AND racun="+idRacun;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "rb="+rb+", racun="+idRacun+", kolicina="+kolicina+", cenaUsluge="+cenaUsluge+", tipUsluge="+tipUsluge.getIdTipUsluge();
    }
    
    
}
