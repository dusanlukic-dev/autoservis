/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PC
 */
public class Racun implements ApstraktniDomenskiObjekat{
    private int idRacun;
    private LocalDate datumIzdavanja;
    private String status;
//    private double iznos;
    private Automehanicar automehanicar;
    private VlasnikVozila vlasnikVozila;
    private List<StavkaRacuna> stavke = new ArrayList<>();

    public Racun() {
    }

    public Racun(int idRacun, LocalDate datumIzdavanja, String status, Automehanicar automehanicar, VlasnikVozila vlasnikVozila) {
        this.idRacun = idRacun;
        this.datumIzdavanja = datumIzdavanja;
        this.status = status;
        this.automehanicar = automehanicar;
        this.vlasnikVozila = vlasnikVozila;
    }
    
    public double getUkupanIznos(){
        return stavke.stream()
                .mapToDouble(StavkaRacuna::getIznos)
                .sum();
    }

    public int getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(int idRacun) {
        this.idRacun = idRacun;
    }

    public LocalDate getDatumIzdavanja() {
        return datumIzdavanja;
    }

    public void setDatumIzdavanja(LocalDate datumIzdavanja) {
        this.datumIzdavanja = datumIzdavanja;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Automehanicar getAutomehanicar() {
        return automehanicar;
    }

    public void setAutomehanicar(Automehanicar automehanicar) {
        this.automehanicar = automehanicar;
    }

    public VlasnikVozila getVlasnikVozila() {
        return vlasnikVozila;
    }

    public void setVlasnikVozila(VlasnikVozila vlasnikVozila) {
        this.vlasnikVozila = vlasnikVozila;
    }

    public List<StavkaRacuna> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaRacuna> stavke) {
        this.stavke = stavke;
    }
    

    @Override
    public String toString() {
        return "Racun{" + "idRacun=" + idRacun + ", datumIzdavanja=" + datumIzdavanja + ", status=" + status + ", automehanicar=" + automehanicar + ", vlasnikVozila=" + vlasnikVozila + ", stavke=" + stavke + '}';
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
        final Racun other = (Racun) obj;
        return this.idRacun == other.idRacun;
    }

    @Override
    public String vratiNazivTabele() {
        return "racun";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new ArrayList<>();
        while(rs.next()){
            Racun racun=new Racun();
            racun.setIdRacun(rs.getInt("idRacun"));
            racun.setDatumIzdavanja(rs.getDate("datumIzdavanja").toLocalDate());
            racun.setStatus(rs.getString("status"));
            
            Automehanicar a=new Automehanicar();
            a.setIdAutomehanicar(rs.getInt("idAutomehanicar"));
            a.setIme(rs.getString("automehanicar.ime"));
            a.setPrezime(rs.getString("automehanicar.prezime"));
            a.setBrojTelefona(rs.getString("automehanicar.brojTelefona"));
            a.setEmail(rs.getString("email"));
            a.setDatumZaposlenja(rs.getDate("datumZaposlenja").toLocalDate());
            a.setPassword(rs.getString("password"));
            
            Mesto m=new Mesto();
            m.setIdMesto(rs.getInt("idMesto"));
            m.setNazivMesta(rs.getString("nazivMesta"));
            
            VlasnikVozila v=new VlasnikVozila();
            v.setIdVlasnik(rs.getInt("idVlasnik"));
            v.setIme(rs.getString("vlasnikvozila.ime"));
            v.setPrezime(rs.getString("vlasnikvozila.prezime"));
            v.setBrojTelefona(rs.getString("vlasnikvozila.brojTelefona"));
            v.setMesto(m);
            
            racun.setAutomehanicar(a);
            racun.setVlasnikVozila(v);
            
            lista.add(racun);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datumIzdavanja,status,automehanicar,vlasnikVozila";
    }

    @Override
    public String vratiVrednostZaUbacivanje() {
        java.sql.Date sqlDatum = java.sql.Date.valueOf(datumIzdavanja);
        return "'"+sqlDatum+"','"+status+"',"+automehanicar.getIdAutomehanicar()+","+vlasnikVozila.getIdVlasnik();
    }

    @Override
    public String vratiPrimarniKLjuc() {
        return "racun.idRacun="+idRacun;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.sql.Date sqlDatum = java.sql.Date.valueOf(datumIzdavanja);
        return "datumIzdavanja='"+sqlDatum+"', status='"+status+"', "
                + "automehanicar="+automehanicar.getIdAutomehanicar()+", vlasnikVozila="+vlasnikVozila.getIdVlasnik();
    }
    
    
    
}
