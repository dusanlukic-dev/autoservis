/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author PC
 */
public class Automehanicar implements ApstraktniDomenskiObjekat{
    private int idAutomehanicar;
    private String ime;
    private String prezime;
    private String brojTelefona;
    private String email;
    private LocalDate datumZaposlenja;
    private String password;

    public Automehanicar() {
    }

    public Automehanicar(int idAutomehanicar, String ime, String prezime, String brojTelefona, String email, LocalDate datumZaposlenja,String password) {
        this.idAutomehanicar = idAutomehanicar;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.email = email;
        this.datumZaposlenja = datumZaposlenja;
        this.password=password;
    }

    public int getIdAutomehanicar() {
        return idAutomehanicar;
    }

    public void setIdAutomehanicar(int idAutomehanicar) {
        this.idAutomehanicar = idAutomehanicar;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDatumZaposlenja() {
        return datumZaposlenja;
    }

    public void setDatumZaposlenja(LocalDate datumZaposlenja) {
        this.datumZaposlenja = datumZaposlenja;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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
        final Automehanicar other = (Automehanicar) obj;
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        return Objects.equals(this.password, other.password);
    }

    

    @Override
    public String vratiNazivTabele() {
        return "automehanicar";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new ArrayList<>();
        while(rs.next()){
            int id=rs.getInt("automehanicar.idAutomehanicar");
            String ime=rs.getString("automehanicar.ime");
            String prezime=rs.getString("automehanicar.prezime");
            String brojTelefona=rs.getString("automehanicar.brojTelefona");
            String email=rs.getString("automehanicar.email");
            LocalDate datumZaposlenja=rs.getDate("automehanicar.datumZaposlenja").toLocalDate();
            String password=rs.getString("automehanicar.password");
            Automehanicar a=new Automehanicar(id, ime, prezime, brojTelefona, email, datumZaposlenja, password);
            lista.add(a);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime,prezime,brojTelefona,email,datumZaposlenja,password";
    }

    @Override
    public String vratiVrednostZaUbacivanje() {
        java.sql.Date sqlDatum = java.sql.Date.valueOf(datumZaposlenja);
        return "'"+ime+"','"+prezime+"','"+brojTelefona+"','"+email+"','"+sqlDatum+"','"+password+"'";
    }

    @Override
    public String vratiPrimarniKLjuc() {
        return "automehanicar.idAutomehanicar="+idAutomehanicar;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.sql.Date sqlDatum = java.sql.Date.valueOf(datumZaposlenja);
        return "ime='"+ime+
            "', prezime='"+prezime+
            "', brojTelefona='"+brojTelefona+
            "', email='"+email+
            "', datumZaposlenja='"+sqlDatum+
            "', password='"+password+"'";
}
    
    
    
}
