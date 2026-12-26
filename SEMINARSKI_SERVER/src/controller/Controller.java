/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Automehanicar;
import domen.AutomehanicarSmena;
import domen.Mesto;
import domen.Racun;
import domen.Smena;
import domen.StavkaRacuna;
import domen.TipUsluge;
import domen.VlasnikVozila;
import java.util.List;
import operacije.ausm.KreirajAuSmSO;
import operacije.ausm.ObrisiAuSmSO;
import operacije.ausm.PromeniAuSmSO;
import operacije.ausm.UcitajAuSmSO;
import operacije.automehanicari.KreirajAutomehanicaraSO;
import operacije.automehanicari.ObrisiAutomehanicaraSO;
import operacije.automehanicari.PromeniAutomehanicaraSO;
import operacije.automehanicari.UcitajAutomehanicareSO;
import operacije.vlasnici.UcitajVlasnikeVozilaSO;
import operacije.login.LoginOperacija;
import operacije.mesta.KreirajMestoSo;
import operacije.mesta.ObrisiMestoSO;
import operacije.mesta.PromeniMestoSO;
import operacije.mesta.UcitajMestaSO;
import operacije.racuni.KreirajRacunSO;
import operacije.racuni.ObrisiRacunSO;
import operacije.racuni.PromeniRacunSO;
import operacije.racuni.UcitajRacuneSO;
import operacije.racuni.stavke.AzurirajStavkuSO;
import operacije.racuni.stavke.ObrisiStavkuSO;
import operacije.racuni.stavke.UcitajStavkeSO;
import operacije.smena.ObrisiSmenuSO;
import operacije.smena.PromeniSmenuSO;
import operacije.smena.UbaciSmenuSO;
import operacije.smena.UcitajSmeneSO;
import operacije.tipoviUsluge.AzurirajTipUslugeSO;
import operacije.tipoviUsluge.KreirajTipUslugeSo;
import operacije.tipoviUsluge.ObrisiTipUslugeSO;
import operacije.tipoviUsluge.UcitajTipoveUslugeSO;
import operacije.vlasnici.AzurirajVlasnikaSO;
import operacije.vlasnici.KreirajVlasnikaSO;
import operacije.vlasnici.ObrisiVlasnikaVozilaSO;

/**
 *
 * @author PC
 */
public class Controller {
    private static Controller instance;

    private Controller() {
    }
    
    public static Controller getInstance(){
        if(instance==null){
            instance=new Controller();
        }
        return instance;
    }

    public Automehanicar login(Automehanicar a) throws Exception {
        LoginOperacija lo=new LoginOperacija();
        lo.izvrsi(a, null);
        System.out.println("KLASA CONTROLLER: "+lo.getAutomehanicar());
        return lo.getAutomehanicar();
    }

    public List<VlasnikVozila> ucitajVlasnikeVozila() throws Exception {
        UcitajVlasnikeVozilaSO operacija=new UcitajVlasnikeVozilaSO();
        operacija.izvrsi(null, null);
        System.out.println("KLASA CONTROLLER: "+operacija.getVlasnici());
        return operacija.getVlasnici();
    }

    public void obrisiVlasnikaVozila(VlasnikVozila v) throws Exception {
        ObrisiVlasnikaVozilaSO ovv=new ObrisiVlasnikaVozilaSO();
        ovv.izvrsi(v, null);
        System.out.println("KLASA CONTROLLER: BRISANJE "+v);
        
    }

    public List<Mesto> ucitajMesta() throws Exception {
        UcitajMestaSO um=new UcitajMestaSO();
        um.izvrsi(null, null);
        System.out.println("KLASA CONTROLLER: "+um.getMesta());
        return um.getMesta();
    }

    public void dodajVlasnika(VlasnikVozila v) throws Exception {
        KreirajVlasnikaSO kv=new KreirajVlasnikaSO();
        kv.izvrsi(v, null);
        System.out.println("KLASA CONTROLLER: DODAVANJE "+v);
    }

    public void azurirajVlasnikaVozila(VlasnikVozila v1) throws Exception {
        AzurirajVlasnikaSO av=new AzurirajVlasnikaSO();
        av.izvrsi(v1, null);
        System.out.println("KLASA CONTROLLER: AZURIRANJE "+v1);
    }

    public List<Racun> ucitajRacune() throws Exception {
        UcitajRacuneSO ur=new UcitajRacuneSO();
        ur.izvrsi(null, null);
        System.out.println("KLASA CONTROLLER: "+ur.getRacuni());
        return ur.getRacuni();
    }

    public List<StavkaRacuna> ucitajStavke(int id) throws Exception {
        UcitajStavkeSO uc=new UcitajStavkeSO();
        uc.izvrsi(id, null);
        System.out.println("KLASA CONTROLLER: "+uc.getStavke());
        return uc.getStavke();
    }

    public void obrisiRacun(Racun r) throws Exception {
        ObrisiRacunSO or=new ObrisiRacunSO();
        or.izvrsi(r, null);
        System.out.println("KLASA CONTROLLER: BRISANJE "+ r);
    }

    public List<Automehanicar> ucitajAutomehanicare() throws Exception {
        UcitajAutomehanicareSO ua=new UcitajAutomehanicareSO();
        ua.izvrsi(null, null);
        System.out.println("KLASA CONTROLLER: "+ua.getAutomehanicari());
        return ua.getAutomehanicari();
    }

    public List<TipUsluge> ucitajTipoveUsluga() throws Exception {
        UcitajTipoveUslugeSO utu=new UcitajTipoveUslugeSO();
        utu.izvrsi(null, null);
        System.out.println("KLASA CONTROLLER: "+utu.getTipoviUsluge());
        return utu.getTipoviUsluge();
    }

    public void kreirajRacun(Racun r) throws Exception {
        KreirajRacunSO kv=new KreirajRacunSO();
        kv.izvrsi(r, null);
        System.out.println("KLASA CONTROLLER: DODAVANJE "+r);
    }

    public void obrisiStavku(StavkaRacuna sr) throws Exception {
        ObrisiStavkuSO os=new ObrisiStavkuSO();
        os.izvrsi(sr, null);
        System.out.println("KLASA CONTROLLER: BRISANJE "+ sr);
    }

    public void azurirajStavku(StavkaRacuna sr) throws Exception {
        AzurirajStavkuSO as=new AzurirajStavkuSO();
        as.izvrsi(sr, null);
        System.out.println("KLASA CONTROLLER: AZURIRANJE "+sr);
    }

    public void promeniRacun(Racun r1) throws Exception {
        PromeniRacunSO pr=new PromeniRacunSO();
        pr.izvrsi(r1, null);
        System.out.println("KLASA CONTROLLER: AZURIRANJE "+r1);
    }

    public void obrisiAutomehanicara(Automehanicar a1) throws Exception {
        ObrisiAutomehanicaraSO oa=new ObrisiAutomehanicaraSO();
        oa.izvrsi(a1, null);
        System.out.println("KLASA CONTROLLER: BRISANJE "+a1);
    }

    public void dodajAutomehanicara(Automehanicar a1) throws Exception {
        KreirajAutomehanicaraSO ka=new KreirajAutomehanicaraSO();
        ka.izvrsi(a1, null);
        System.out.println("KLASA CONTROLLER: DODAVANJE "+a1);
    }

    public void azurirajAutomehanicara(Automehanicar a2) throws Exception {
        PromeniAutomehanicaraSO pa=new PromeniAutomehanicaraSO();
        pa.izvrsi(a2, null);
        System.out.println("KLASA CONTROLLER: AZURIRANJE "+a2);
    }

    public void obrisiTipUsluge(TipUsluge tu) throws Exception {
        ObrisiTipUslugeSO otu=new ObrisiTipUslugeSO();
        otu.izvrsi(tu, null);
        System.out.println("KLASA CONTROLLER: BRISANJE "+tu);
    }

    public void dodajTipUsluge(TipUsluge tu) throws Exception {
        KreirajTipUslugeSo ktu=new KreirajTipUslugeSo();
        ktu.izvrsi(tu, null);
        System.out.println("KLASA CONTROLLER: DODAVANJE "+tu);
    }

    public void azurirajTipUsluge(TipUsluge tu1) throws Exception {
        AzurirajTipUslugeSO atu=new AzurirajTipUslugeSO();
        atu.izvrsi(tu1, null);
        System.out.println("KLASA CONTROLLER: AZURIRANJE "+tu1);
    }

    public void dodajMesto(Mesto m) throws Exception {
        KreirajMestoSo ktu=new KreirajMestoSo();
        ktu.izvrsi(m, null);
        System.out.println("KLASA CONTROLLER: DODAVANJE "+m);
    }
    
    public void azurirajMesto(Mesto m1) throws Exception {
        PromeniMestoSO pm=new PromeniMestoSO();
        pm.izvrsi(m1, null);
        System.out.println("KLASA CONTROLLER: AZURIRANJE "+m1);
    }

    public void obrisiMesto(Mesto m1) throws Exception {
        ObrisiMestoSO om=new ObrisiMestoSO();
        om.izvrsi(m1, null);
        System.out.println("KLASA CONTROLLER: BRISANJE "+m1);
    }

    public void dodajSmenu(Smena s) throws Exception {
        UbaciSmenuSO us=new UbaciSmenuSO();
        us.izvrsi(s, null);
        System.out.println("KLASA CONTROLLER: DODAVANJE "+s);
    }

    public void azurirajSmenu(Smena s1) throws Exception {
        PromeniSmenuSO ps=new PromeniSmenuSO();
        ps.izvrsi(s1, null);
        System.out.println("KLASA CONTROLLER: AZURIRANJE "+s1);
    }

    public List<Smena> ucitajSmene() throws Exception {
        UcitajSmeneSO us=new UcitajSmeneSO();
        us.izvrsi(null, null);
        System.out.println("KLASA CONTROLLER: "+us.getSmene());
        return us.getSmene();
    }

    public void obrisiSmenu(Smena s2) throws Exception {
        ObrisiSmenuSO os=new ObrisiSmenuSO();
        os.izvrsi(s2, null);
        System.out.println("KLASA CONTROLLER: BRISANJE "+s2);
    }

    public void dodajAuSm(AutomehanicarSmena as) throws Exception {
        KreirajAuSmSO kas=new KreirajAuSmSO();
        kas.izvrsi(as, null);
        System.out.println("KLASA CONTROLLER: DODAVANJE "+as);
    }

    public void azurirajAuSm(AutomehanicarSmena as1) throws Exception {
        PromeniAuSmSO pas=new PromeniAuSmSO();
        pas.izvrsi(as1, null);
         System.out.println("KLASA CONTROLLER: AZURIRANJE "+as1);
    }

    public void obrisiAuSm(AutomehanicarSmena as2) throws Exception {
        ObrisiAuSmSO oas=new ObrisiAuSmSO();
        oas.izvrsi(as2, null);
        System.out.println("KLASA CONTROLLER: BRISANJE "+as2);
    }

    public List<AutomehanicarSmena> ucitajAuSm() throws Exception {
        UcitajAuSmSO uas=new UcitajAuSmSO();
        uas.izvrsi(null, null);
        System.out.println("KLASA CONTROLLER: "+uas.getListaAuSm());
        return uas.getListaAuSm();
    }
}
