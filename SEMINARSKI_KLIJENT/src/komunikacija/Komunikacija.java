/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import domen.Automehanicar;
import domen.AutomehanicarSmena;
import domen.Mesto;
import domen.Racun;
import domen.Smena;
import domen.StavkaRacuna;
import domen.TipUsluge;
import domen.VlasnikVozila;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class Komunikacija {
    private Socket socket;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private static Komunikacija instance;

    private Komunikacija() {
       
    }
    
    public static Komunikacija getInstance(){
        if(instance==null){
            instance=new Komunikacija();
        }
        return instance;
    }
    
    public void konekcija(){
        try {
            socket=new Socket("localhost", 9999);
            posiljalac=new Posiljalac(socket);
            primalac=new Primalac(socket);
        } catch (IOException ex) {
            System.out.println("Server nije povezan.");
            ex.printStackTrace();
        }
    }

    public Automehanicar login(String email, String password) {
        Automehanicar a=new Automehanicar();
        a.setEmail(email);
        a.setPassword(password);
        Zahtev zahtev=new Zahtev(a, Operacija.LOGIN);
        
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        a=(Automehanicar) odgovor.getOdgovor();
        return a;
    }

    public List<VlasnikVozila> ucitajVlasnikeVozila() {
        List<VlasnikVozila> vlasnici=new ArrayList<>();
        Zahtev z=new Zahtev(null, Operacija.UCITAJ_VLASNIKE);
        Odgovor odgovor=new Odgovor();
        posiljalac.posalji(z);
        
        odgovor=(Odgovor) primalac.primi();
        vlasnici=(List<VlasnikVozila>) odgovor.getOdgovor();
        return vlasnici;
    }

    public void obrisiVlasnikaVozila(VlasnikVozila v) throws Exception {
        Zahtev z=new Zahtev(v, Operacija.OBRISI_VLASNIKA_VOZILA);
        Odgovor odgovor=new Odgovor();
        posiljalac.posalji(z);
        
        odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
        //    JOptionPane.showMessageDialog(null, "Sistem je obrisao vlasnika vozila.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
            System.out.println("Sistem je obrisao vlasnika.");
        }
        else{
        //    JOptionPane.showMessageDialog(null, "Sistem ne moze da obrise vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
        //    ((Exception)odgovor.getOdgovor()).printStackTrace();
        //   throw  new Exception("GRESKA");
            System.out.println("Sistem nije obrisao vlasnika.");
            throw (Exception) odgovor.getOdgovor();
        }
    }
    
    public List<Mesto> ucitajMesta(){
        List<Mesto> mesta=new ArrayList<>();
        Zahtev z=new Zahtev(null, Operacija.UCITAJ_MESTA);
        Odgovor odgovor=new Odgovor();
        posiljalac.posalji(z);
        
        odgovor=(Odgovor) primalac.primi();
        mesta=(List<Mesto>) odgovor.getOdgovor();
        return mesta;
    }

    public void dodajVlasnika(VlasnikVozila v) {
        Zahtev z=new Zahtev(v, Operacija.DODAJ_VLASNIKA);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno dodat vlasnik vozila.");
        }
        else{
            System.out.println("Greska u dodavanju vlasnika vozila.");
        }
    }

    public void azurirajVlasnika(VlasnikVozila v) {
        Zahtev z=new Zahtev(v, Operacija.AZURIRAJ_VLASNIKA);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno azuriran vlasnik vozila.");
            kordinator.Kordinator.getInstance().osveziFormu();
        }
        else{
            System.out.println("Greska u azuriranju vlasnika vozila.");
        }
    }

    public List<Racun> ucitajRacune() {
        List<Racun> racuni=new ArrayList<>();
        Zahtev z=new Zahtev(null, Operacija.UCITAJ_RACUNE);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        racuni=(List<Racun>) odgovor.getOdgovor();
        System.out.println("KLASA KOMUNIKACIJA: "+racuni);
        return racuni;
    }

    public List<StavkaRacuna> ucitajStavke(int idRacun) {
        List<StavkaRacuna> stavke=new ArrayList<>();
        Zahtev z=new Zahtev(idRacun, Operacija.UCITAJ_STAVKE_RACUNA);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        stavke=(List<StavkaRacuna>) odgovor.getOdgovor();
        System.out.println("KLASA KOMUNIKACIJA: "+stavke);
        return stavke;
    }

    public void obrisiRacun(Racun r) throws Exception {
        Zahtev z=new Zahtev(r, Operacija.OBRISI_RACUN);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Sistem je obrisao racun.");
        }
        else{
            System.out.println("Sistem nije obrisao racun.");
            throw (Exception) odgovor.getOdgovor();
        }
    }

    public List<TipUsluge> ucitajTipoveUsluge() {
        List<TipUsluge> tipoviUsluge=new ArrayList<>();
        Zahtev z=new Zahtev(null, Operacija.UCITAJ_TIPOVE_USLUGE);
        Odgovor odgovor=new Odgovor();
        posiljalac.posalji(z);
        
        odgovor=(Odgovor) primalac.primi();
        tipoviUsluge=(List<TipUsluge>) odgovor.getOdgovor();
        return tipoviUsluge;
    }

    public List<Automehanicar> ucitajAutomehanicare() {
        List<Automehanicar> automehanicari=new ArrayList<>();
        Zahtev z=new Zahtev(null, Operacija.UCITAJ_AUTOMEHANICARE);
        Odgovor odgovor=new Odgovor();
        posiljalac.posalji(z);
        
        odgovor=(Odgovor) primalac.primi();
        automehanicari=(List<Automehanicar>) odgovor.getOdgovor();
        return automehanicari;
    }

    public void kreirajRacun(Racun r) {
        Zahtev z=new Zahtev(r, Operacija.DODAJ_RACUN);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno dodat racun.");
        }
        else{
            System.out.println("Greska u dodavanju racuna.");
        }
    }

    public void obrisiStavku(StavkaRacuna sr) throws Exception {
        Zahtev z=new Zahtev(sr, Operacija.OBRISI_STAVKU_RACUNA);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Sistem je obrisao stavku racuna.");
        }
        else{
            System.out.println("Sistem nije obrisao stavku racuna.");
            throw (Exception) odgovor.getOdgovor();
        }
    }

    public void azurirajStavku(StavkaRacuna sr) {
        Zahtev z=new Zahtev(sr, Operacija.AZURIRAJ_STAVKU);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno azuriranje stavke.");
//PROBLEM            kordinator.Kordinator.getInstance().osveziFormu();
             kordinator.Kordinator.getInstance().osveziRacuneFormu();
        }
        else{
            System.out.println("Greska u azuriranju stavke.");
        }
    }

    public void promeniRacun(Racun r) {
        Zahtev z=new Zahtev(r, Operacija.PROMENI_RACUN);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno azuriranje racuna.");
//PROBLEM            kordinator.Kordinator.getInstance().osveziFormu();
             kordinator.Kordinator.getInstance().osveziRacuneFormu();
        }
        else{
            System.out.println("Greska u azuriranju racuna.");
        }
    }

    public void obrisiAutomehanicara(Automehanicar a) throws Exception {
        Zahtev z=new Zahtev(a, Operacija.OBRISI_AUTOMEHANICARA);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Sistem je obrisao automehanicara.");
        }
        else{
            System.out.println("Sistem nije obrisao automehanicara.");
            throw (Exception) odgovor.getOdgovor();
        }
    }

    public void dodajAutomehanicara(Automehanicar a) {
        Zahtev z=new Zahtev(a, Operacija.DODAJ_AUTOMEHANICARA);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno dodat automehanicar.");
        }
        else{
            System.out.println("Greska u dodavanju automehanicara.");
        }
    }

    public void azurirajAutomehanicara(Automehanicar a) {
        Zahtev z=new Zahtev(a, Operacija.AZURIRAJ_AUTOMEHANICARA);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno azuriran automehanicar.");
            kordinator.Kordinator.getInstance().osveziFormu();
        }
        else{
            System.out.println("Greska u azuriranju automehanicara.");
        }
    }

    public void obrisiTipUsluge(TipUsluge tu) throws Exception {
        Zahtev z=new Zahtev(tu, Operacija.OBRISI_TIP_USLUGE);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Sistem je obrisao tip usluge.");
        }
        else{
            System.out.println("Sistem nije obrisao tip usluge.");
            throw (Exception) odgovor.getOdgovor();
        }
    }

    public void azurirajTipUsluge(TipUsluge tu) {
        Zahtev z=new Zahtev(tu, Operacija.AZURIRAJ_TIP_USLUGE);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno azuriran tip usluge.");
            kordinator.Kordinator.getInstance().osveziFormu();
        }
        else{
            System.out.println("Greska u azuriranju tipa usluge.");
        }
        
        
    }

    public void dodajTipUsluge(TipUsluge tu) {
        Zahtev z=new Zahtev(tu, Operacija.DODAJ_TIP_USLUGE);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno dodat tip usluge.");
        }
        else{
            System.out.println("Greska u dodavanju tipa usluge.");
        }
    }

    public void dodajMesto(Mesto m) {
        Zahtev z=new Zahtev(m, Operacija.DODAJ_MESTO);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno dodato mesto.");
        }
        else{
            System.out.println("Greska u dodavanju mesta.");
        }
    }

    public void azurirajMesto(Mesto m) {
        Zahtev z=new Zahtev(m, Operacija.AZURIRAJ_MESTO);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno azuriran mesto.");
            kordinator.Kordinator.getInstance().osveziFormu();
        }
        else{
            System.out.println("Greska u azuriranju mesto.");
        }
    }

    public void obrisiMesto(Mesto m) throws Exception {
        Zahtev z=new Zahtev(m, Operacija.OBRISI_MESTO);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Sistem je obrisao mesto.");
        }
        else{
            System.out.println("Sistem nije obrisao mesto.");
            throw (Exception) odgovor.getOdgovor();
        }
    }

    public void dodajSmenu(Smena s) {
        Zahtev z=new Zahtev(s, Operacija.DODAJ_SMENU);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno dodata smena.");
        }
        else{
            System.out.println("Greska u dodavanju smene.");
        }
    }

    public void azurirajSmenu(Smena s) {
        Zahtev z=new Zahtev(s, Operacija.AZURIRAJ_SMENU);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno azurirana smena.");
            kordinator.Kordinator.getInstance().osveziFormu();
        }
        else{
            System.out.println("Greska u azuriranju smene.");
        }
    }

    public List<Smena> ucitajSmene() {
        List<Smena> smene=new ArrayList<>();
        Zahtev z=new Zahtev(null, Operacija.UCITAJ_SMENE);
        Odgovor odgovor=new Odgovor();
        posiljalac.posalji(z);
        
        odgovor=(Odgovor) primalac.primi();
        smene=(List<Smena>) odgovor.getOdgovor();
        return smene;
    }

    public void obrisiSmenu(Smena s) throws Exception {
        Zahtev z=new Zahtev(s, Operacija.OBRISI_SMENU);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Sistem je obrisao smenu.");
        }
        else{
            System.out.println("Sistem nije obrisao smenu.");
            throw (Exception) odgovor.getOdgovor();
        }
    }

    public void dodajAuSm(AutomehanicarSmena as) {
        Zahtev z=new Zahtev(as, Operacija.DODAJ_AU_SM);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno dodata smena za automehanicara.");
        }
        else{
            System.out.println("Greska u dodavanju smene za automehanicara.");
        }
    }

    public void azurirajAutSm(AutomehanicarSmena as) {
        Zahtev z=new Zahtev(as, Operacija.AZURIRAJ_AU_SM);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Uspesno azurirana smena za automehanicara.");
            kordinator.Kordinator.getInstance().osveziFormu();
        }
        else{
            System.out.println("Greska u azuriranju smene za automehanicara.");
        }
    }

    public void obrisiAuSm(AutomehanicarSmena as) throws Exception {
        Zahtev z=new Zahtev(as, Operacija.OBRISI_AU_SM);
        posiljalac.posalji(z);
        
        Odgovor odgovor=(Odgovor) primalac.primi();
        if(odgovor.getOdgovor()==null){
            System.out.println("Sistem je obrisao smenu za automehanicara.");
        }
        else{
            System.out.println("Sistem nije obrisao smenu za automehanicara.");
            throw (Exception) odgovor.getOdgovor();
        }
    }

    public List<AutomehanicarSmena> ucitajAuSm() {
        List<AutomehanicarSmena> listaAuSm=new ArrayList<>();
        Zahtev z=new Zahtev(null, Operacija.UCITAJ_AU_SM);
        Odgovor odgovor=new Odgovor();
        posiljalac.posalji(z);
        
        odgovor=(Odgovor) primalac.primi();
        listaAuSm=(List<AutomehanicarSmena>) odgovor.getOdgovor();
        return listaAuSm;
    }

    

    

    
    
}
