/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kordinator;

import controllers.DodajAuSmController;
import controllers.DodajAutomehanicaraController;
import controllers.DodajMestoController;
import controllers.DodajSmenuController;
import controllers.DodajStavkuController;
import controllers.DodajTipUslugeController;
import controllers.DodajVlasnikaController;
import controllers.GlavnaFormaController;
import controllers.LoginController;
import controllers.PretragaRacunaController;
import controllers.PrikazAuSmController;
import controllers.PrikazAutomehanicaraController;
import controllers.PrikazMestaController;
import controllers.PrikazRacunaController;
import controllers.PrikazSmenaController;
import controllers.PrikazTipovaUslugaController;
import controllers.PrikazVlasnikaController;
import domen.Automehanicar;
import forme.DodajAuSmForma;
import forme.DodajAutomehanicaraForma;
import forme.DodajMestoForma;
import forme.DodajSmenuForma;
import forme.nepotebno.DodajStavkuForma;
import forme.DodajTipUslugeForma;
import forme.DodajVlasnikaVozilaForma;
import forme.GlavnaForma;
import forme.LoginForma;
import forme.ModForme;
import forme.PretragaRacunaForma;
import forme.PrikazAuSmForma;
import forme.PrikazAutomehanicaraForma;
import forme.PrikazMestaForma;
import forme.PrikazRacunaForma;
import forme.PrikazSmenaForma;
import forme.PrikazTipovaUslugaForma;
import forme.PrikazVlasnikaForma;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author PC
 */
public class Kordinator {
    private Automehanicar ulogovani;
    private static Kordinator instance;
    private LoginController loginController;
    private GlavnaFormaController glavnaFormaController;
    private PrikazVlasnikaController prikazVlasnikaFormaController;
    private DodajVlasnikaController dodajVlasnikaController;
    private Map<String,Object> parametri;
    private PrikazRacunaController prikazRacunaController;
    private DodajStavkuController dodajStavkuController;
    private PrikazAutomehanicaraController prikazAutomehanicaraController; 
    private DodajAutomehanicaraController dodajAutomehanicaraController;
    private PrikazTipovaUslugaController prikazTipovaUslugaController;
    private DodajTipUslugeController dodajTipUslugeController;
    private DodajMestoController dodajMestoController;
    private PrikazMestaController prikazMestaController;
    private DodajSmenuController dodajSmenuController;
    private PrikazSmenaController prikazSmenaController;
    private PrikazAuSmController prikazAuSmController;
    private DodajAuSmController dodajAuSmController;
    private PretragaRacunaController pretragaRacunaController;

    private Kordinator() {
        parametri=new HashMap<>();
    }
    
    public static Kordinator getInstance(){
        if(instance==null){
            instance=new Kordinator();
        }
        return instance;
    }

    public void otvoriLoginFormu() {
        loginController=new LoginController(new LoginForma());
        loginController.otvoriFormu();
    }

    public void otvoriGlavnuFormu() {
        glavnaFormaController=new GlavnaFormaController(new GlavnaForma());
        glavnaFormaController.otvoriFormu();
    }

    public Automehanicar getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Automehanicar ulogovani) {
        this.ulogovani = ulogovani;
    }

    public void otvoriPrikazVlasnikaFormu() {
        prikazVlasnikaFormaController=new PrikazVlasnikaController(new PrikazVlasnikaForma());
        prikazVlasnikaFormaController.otvoriFormu();
    }

    public void otvoriDodajVlasnikaFormu() {
        dodajVlasnikaController=new DodajVlasnikaController(new DodajVlasnikaVozilaForma());
        dodajVlasnikaController.otvoriFormu(ModForme.DODAJ);
    }

    public void dodajParam(String s,Object o){
        parametri.put(s, o);
    }
    
    public Object vratiParam(String s){
        return parametri.get(s);
    }

    public void otvoriIzmeniVlasnikaFormu() {
        dodajVlasnikaController=new DodajVlasnikaController(new DodajVlasnikaVozilaForma());
        dodajVlasnikaController.otvoriFormu(ModForme.IZMENI);
         
    }

    public void osveziFormu() {
        if(prikazVlasnikaFormaController!=null){
            prikazVlasnikaFormaController.osveziFormu();
        }
        if(prikazAutomehanicaraController != null){
            prikazAutomehanicaraController.osveziFormu();
        }
        if(prikazTipovaUslugaController!=null){
            prikazTipovaUslugaController.osveziFormu();
        }
        if(prikazMestaController!=null){
            prikazMestaController.osveziFormu();
        }
        if(prikazSmenaController!=null){
            prikazSmenaController.osveziFormu();
        }
        if(prikazAuSmController!=null){
            prikazAuSmController.osveziFormu();
        }
        if(pretragaRacunaController!=null){
            pretragaRacunaController.osveziFormu();
        }
    }
    
    public void otvoriPrikazRacunaFormu(){
        prikazRacunaController=new PrikazRacunaController(new PrikazRacunaForma());
        prikazRacunaController.otvoriFormu();
    }

    public void otvoriIzmeniStavkuFormu() {
        dodajStavkuController=new DodajStavkuController(new DodajStavkuForma());
        dodajStavkuController.otvoriFormu(ModForme.IZMENI);
    }

    public void osveziRacuneFormu() {
        if(prikazRacunaController != null){
            prikazRacunaController.osveziFormu();
        }
    }

    public void otvoriGlavnuFormu(ModForme modForme) {
        glavnaFormaController=new GlavnaFormaController(new GlavnaForma());
        glavnaFormaController.otvoriFormu(modForme);
    }

    public void otvoriPrikazAutomehanicaraFormu() {
        prikazAutomehanicaraController=new PrikazAutomehanicaraController(new PrikazAutomehanicaraForma());
        prikazAutomehanicaraController.otvoriFormu();
    }

    public void otvoriIzmeniAutomehanicaraFormu() {
        dodajAutomehanicaraController=new DodajAutomehanicaraController(new DodajAutomehanicaraForma());
        dodajAutomehanicaraController.otvoriFormu(ModForme.IZMENI);
    }

    public void otvoriDodajAutomehanicaraFormu() {
        dodajAutomehanicaraController=new DodajAutomehanicaraController(new DodajAutomehanicaraForma());
        dodajAutomehanicaraController.otvoriFormu(ModForme.DODAJ);
    }

    public void otvoriPrikazTipovaUslugaFormu() {
        prikazTipovaUslugaController=new PrikazTipovaUslugaController(new PrikazTipovaUslugaForma());
        prikazTipovaUslugaController.otvoriFormu(ModForme.IZMENI);
    }
    
    public void otvoriDodajTipUslugeFormu() {
        dodajTipUslugeController=new DodajTipUslugeController(new DodajTipUslugeForma());
        dodajTipUslugeController.otvoriFormu(ModForme.DODAJ);
    }

    public void otvoriIzmeniTipUslugeFormu() {
        dodajTipUslugeController=new DodajTipUslugeController(new DodajTipUslugeForma());
        dodajTipUslugeController.otvoriFormu(ModForme.IZMENI);
    }

    public void otvoriDodajMestoFormu() {
        dodajMestoController=new DodajMestoController(new DodajMestoForma());
        dodajMestoController.otvoriFormu(ModForme.DODAJ);
    }

    public void otvoriIzmeniMestoFormu() {
        dodajMestoController=new DodajMestoController(new DodajMestoForma());
        dodajMestoController.otvoriFormu(ModForme.IZMENI);
    }

    public void otvoriPrikazMestaFormu() {
        prikazMestaController=new PrikazMestaController(new PrikazMestaForma());
        prikazMestaController.otvoriFormu();
    }

    public void otvoriDodajSmenuFormu() {
        dodajSmenuController=new DodajSmenuController(new DodajSmenuForma());
        dodajSmenuController.otvoriFormu(ModForme.DODAJ);
    }

    public void otvoriPrikazSmenaFormu() {
        prikazSmenaController=new PrikazSmenaController(new PrikazSmenaForma());
        prikazSmenaController.otvoriFormu();
    }

    public void otvoriIzmeniSmenuFormu() {
        dodajSmenuController=new DodajSmenuController(new DodajSmenuForma());
        dodajSmenuController.otvoriFormu(ModForme.IZMENI);
    }

    public void otvoriPrikazAuSmFormu() {
        prikazAuSmController=new PrikazAuSmController(new PrikazAuSmForma());
        prikazAuSmController.otvoriFormu();
    }

    public void otvoriDodajAuSmFormu() {
        dodajAuSmController=new DodajAuSmController(new DodajAuSmForma());
        dodajAuSmController.otvoriFormu(ModForme.DODAJ);
    }
    
    public void otvoriIzmeniAuSmFormu() {
        dodajAuSmController=new DodajAuSmController(new DodajAuSmForma());
        dodajAuSmController.otvoriFormu(ModForme.IZMENI);
    }

    public void otvoriDodajStavkuFormu() {
        dodajStavkuController=new DodajStavkuController(new DodajStavkuForma());
        dodajStavkuController.otvoriFormu(ModForme.DODAJ);
    }

    public void otvoriPretragaRacunaForma() {
        pretragaRacunaController=new PretragaRacunaController(new PretragaRacunaForma());
        pretragaRacunaController.otvoriFormu();
    }

    

    
}
