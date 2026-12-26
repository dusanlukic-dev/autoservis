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
public class AutomehanicarSmena implements ApstraktniDomenskiObjekat{
    private int idAS;
    private LocalDate datumSmene;
    private Automehanicar automehanicar;
    private Smena smena;

    public AutomehanicarSmena() {
    }

    public AutomehanicarSmena(int idAS, LocalDate datumSmene, Automehanicar automehanicar, Smena smena) {
        this.idAS = idAS;
        this.datumSmene = datumSmene;
        this.automehanicar = automehanicar;
        this.smena = smena;
    }

    public int getIdAS() {
        return idAS;
    }

    public void setIdAS(int idAS) {
        this.idAS = idAS;
    }

    public LocalDate getDatumSmene() {
        return datumSmene;
    }

    public void setDatumSmene(LocalDate datumSmene) {
        this.datumSmene = datumSmene;
    }

    public Automehanicar getAutomehanicar() {
        return automehanicar;
    }

    public void setAutomehanicar(Automehanicar automehanicar) {
        this.automehanicar = automehanicar;
    }

    public Smena getSmena() {
        return smena;
    }

    public void setSmena(Smena smena) {
        this.smena = smena;
    }

    @Override
    public String toString() {
        return "AutomehanicarSmena{" + "idAS=" + idAS + ", datumSmene=" + datumSmene + ", automehanicar=" + automehanicar + ", smena=" + smena + '}';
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
        final AutomehanicarSmena other = (AutomehanicarSmena) obj;
        return this.idAS == other.idAS;
    }

    @Override
    public String vratiNazivTabele() {
        return "automehanicarsmena";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new ArrayList<>();
        while(rs.next()){
            AutomehanicarSmena as=new AutomehanicarSmena();
            as.setIdAS(rs.getInt("idAS"));
            as.setDatumSmene(rs.getDate("datumSmene").toLocalDate());
            
            Automehanicar a=new Automehanicar();
            a.setIdAutomehanicar(rs.getInt("idAutomehanicar"));
            a.setIme(rs.getString("automehanicar.ime"));
            a.setPrezime(rs.getString("automehanicar.prezime"));
            a.setBrojTelefona(rs.getString("automehanicar.brojTelefona"));
            a.setEmail(rs.getString("email"));
            a.setDatumZaposlenja(rs.getDate("datumZaposlenja").toLocalDate());
            a.setPassword(rs.getString("password"));
            
            Smena s=new Smena();
            s.setIdSmena(rs.getInt("idSmena"));
            s.setNazivSmena(rs.getString("nazivSmene"));
            
            as.setAutomehanicar(a);
            as.setSmena(s);
            
            lista.add(as);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datumSmene,automehanicar,smena";
    }

    @Override
    public String vratiVrednostZaUbacivanje() {
        java.sql.Date sqlDatum = java.sql.Date.valueOf(datumSmene);
        return "'"+sqlDatum+"',"+automehanicar.getIdAutomehanicar()+","+smena.getIdSmena();
    }

    @Override
    public String vratiPrimarniKLjuc() {
        return "automehanicarsmena.idAS="+idAS;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.sql.Date sqlDatum = java.sql.Date.valueOf(datumSmene);
        return "datumSmene='"+sqlDatum+"', automehanicar="+automehanicar.getIdAutomehanicar()+", smena="+smena.getIdSmena();
    }
    
    
}
