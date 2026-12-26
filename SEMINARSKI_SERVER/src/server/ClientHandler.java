/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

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
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import static komunikacija.Operacija.DODAJ_SMENU;
import static komunikacija.Operacija.DODAJ_TIP_USLUGE;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;

/**
 *
 * @author PC
 */
public class ClientHandler extends Thread {
    Socket socket;
    Primalac primalac;
    Posiljalac posiljalac;
    boolean kraj=false;

    public ClientHandler(Socket s) {
        this.socket=s;
        posiljalac=new Posiljalac(socket);
        primalac=new Primalac(socket);
    }
    
    

    @Override
    public void run() {
        
        while(!kraj){
            try{
                Zahtev zahtev=(Zahtev) primalac.primi();
                Odgovor odgovor=new Odgovor();
                switch (zahtev.getOperacija()) {
                    case LOGIN:
                        Automehanicar a=(Automehanicar) zahtev.getParam();
                        a=controller.Controller.getInstance().login(a);
                        odgovor.setOdgovor(a);
                        break;
                        
                    case UCITAJ_VLASNIKE:
                        List<VlasnikVozila> vlasnici=controller.Controller.getInstance().ucitajVlasnikeVozila();
                        odgovor.setOdgovor(vlasnici);
                        break;
                        
                    case OBRISI_VLASNIKA_VOZILA:
                        try{
                            VlasnikVozila v=(VlasnikVozila) zahtev.getParam();
                            controller.Controller.getInstance().obrisiVlasnikaVozila(v);
                            odgovor.setOdgovor(null);
                        }catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                        
                    case UCITAJ_MESTA:
                        List<Mesto> mesta=controller.Controller.getInstance().ucitajMesta();
                        odgovor.setOdgovor(mesta);
                        break;
                        
                    case DODAJ_VLASNIKA:
                        VlasnikVozila v=(VlasnikVozila) zahtev.getParam();
                        controller.Controller.getInstance().dodajVlasnika(v);
                        odgovor.setOdgovor(null);
                        break;
                        
                    case AZURIRAJ_VLASNIKA:
                        VlasnikVozila v1=(VlasnikVozila) zahtev.getParam();
                        controller.Controller.getInstance().azurirajVlasnikaVozila(v1);
                        odgovor.setOdgovor(null);
                        break;
                        
                    case UCITAJ_RACUNE:
                        List<Racun> racuni=controller.Controller.getInstance().ucitajRacune();
                        System.out.println("KLASA CLIENTHANDLER: "+racuni);
                        odgovor.setOdgovor(racuni);
                        break;
                        
                    case UCITAJ_STAVKE_RACUNA:
                        List<StavkaRacuna> stavke=controller.Controller.getInstance().ucitajStavke((int)zahtev.getParam());
                        System.out.println("KLASA CLIENTHANDLER: "+stavke);
                        odgovor.setOdgovor(stavke);
                        break;
                        
                    case OBRISI_RACUN:
                        try{
                            Racun r=(Racun) zahtev.getParam();
                            controller.Controller.getInstance().obrisiRacun(r);
                            odgovor.setOdgovor(null);
                        }
                        catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                        
                    case UCITAJ_AUTOMEHANICARE:
                        List<Automehanicar> automehanicari=controller.Controller.getInstance().ucitajAutomehanicare();
                        System.out.println("KLASA CLIENTHANDLER: "+automehanicari);
                        odgovor.setOdgovor(automehanicari);
                        break;
                        
                    case UCITAJ_TIPOVE_USLUGE:
                        List<TipUsluge> tipoviUsluge=controller.Controller.getInstance().ucitajTipoveUsluga();
                        System.out.println("KLASA CLIENTHANDLER: "+tipoviUsluge);
                        odgovor.setOdgovor(tipoviUsluge);
                        break;
                        
                    case DODAJ_RACUN:
                        Racun r=(Racun) zahtev.getParam();
                        controller.Controller.getInstance().kreirajRacun(r);
                        odgovor.setOdgovor(null);
                        break;
                        
                    case OBRISI_STAVKU_RACUNA:
                        try{
                            StavkaRacuna sr=(StavkaRacuna) zahtev.getParam();
                            controller.Controller.getInstance().obrisiStavku(sr);
                            odgovor.setOdgovor(null);
                        }
                        catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                        
                    case AZURIRAJ_STAVKU:
                        StavkaRacuna sr=(StavkaRacuna) zahtev.getParam();
                        controller.Controller.getInstance().azurirajStavku(sr);
                        odgovor.setOdgovor(null);
                        break;
                        
                    case PROMENI_RACUN:
                        Racun r1=(Racun) zahtev.getParam();
                        controller.Controller.getInstance().promeniRacun(r1);
                        odgovor.setOdgovor(null);
                        break;
                        
                    case OBRISI_AUTOMEHANICARA:
                        try{
                            Automehanicar a1=(Automehanicar) zahtev.getParam();
                            controller.Controller.getInstance().obrisiAutomehanicara(a1);
                            odgovor.setOdgovor(null);
                        }catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                        
                    case DODAJ_AUTOMEHANICARA:
                        Automehanicar a1=(Automehanicar) zahtev.getParam();
                        controller.Controller.getInstance().dodajAutomehanicara(a1);
                        odgovor.setOdgovor(null);
                        break;
                        
                    case AZURIRAJ_AUTOMEHANICARA:
                        Automehanicar a2=(Automehanicar) zahtev.getParam();
                        controller.Controller.getInstance().azurirajAutomehanicara(a2);
                        odgovor.setOdgovor(null);
                        break;
                        
                    case OBRISI_TIP_USLUGE:
                        try{
                            TipUsluge tu=(TipUsluge) zahtev.getParam();
                            controller.Controller.getInstance().obrisiTipUsluge(tu);
                            odgovor.setOdgovor(null);
                        }catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                        
                    case DODAJ_TIP_USLUGE:
                        TipUsluge tu=(TipUsluge) zahtev.getParam();
                        controller.Controller.getInstance().dodajTipUsluge(tu);
                        odgovor.setOdgovor(null);
                        break;
                        
                    case AZURIRAJ_TIP_USLUGE:
                        TipUsluge tu1=(TipUsluge) zahtev.getParam();
                        controller.Controller.getInstance().azurirajTipUsluge(tu1);
                        odgovor.setOdgovor(null);
                        break;
                        
                    case DODAJ_MESTO:
                        Mesto m=(Mesto) zahtev.getParam();
                        controller.Controller.getInstance().dodajMesto(m);
                        odgovor.setOdgovor(null);
                        break;    
                        
                        case OBRISI_MESTO:
                            try{
                            Mesto m1=(Mesto) zahtev.getParam();
                            controller.Controller.getInstance().obrisiMesto(m1);
                            odgovor.setOdgovor(null);
                        }catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                        case AZURIRAJ_MESTO:
                            Mesto m1=(Mesto) zahtev.getParam();
                            controller.Controller.getInstance().azurirajMesto(m1);
                            odgovor.setOdgovor(null);
                            break;
                        case DODAJ_SMENU:
                            Smena s=(Smena) zahtev.getParam();
                            controller.Controller.getInstance().dodajSmenu(s);
                            odgovor.setOdgovor(null);
                            break;  
                            
                        case AZURIRAJ_SMENU:
                            Smena s1=(Smena) zahtev.getParam();
                            controller.Controller.getInstance().azurirajSmenu(s1);
                            odgovor.setOdgovor(null);
                            break;
                            
                        case UCITAJ_SMENE:
                            List<Smena> smene=controller.Controller.getInstance().ucitajSmene();
                            System.out.println("KLASA CLIENTHANDLER: "+smene);
                            odgovor.setOdgovor(smene);
                            break;
                            
                        case OBRISI_SMENU:
                            try{
                                Smena s2=(Smena) zahtev.getParam();
                                controller.Controller.getInstance().obrisiSmenu(s2);
                                odgovor.setOdgovor(null);
                            }catch(Exception e){
                                odgovor.setOdgovor(e);
                            }
                            break;
                            
                            case DODAJ_AU_SM:
                            AutomehanicarSmena as=(AutomehanicarSmena) zahtev.getParam();
                            controller.Controller.getInstance().dodajAuSm(as);
                            odgovor.setOdgovor(null);
                            break; 
                            
                            case AZURIRAJ_AU_SM:
                            AutomehanicarSmena as1=(AutomehanicarSmena) zahtev.getParam();
                            controller.Controller.getInstance().azurirajAuSm(as1);
                            odgovor.setOdgovor(null);
                            break;
                            
                            case OBRISI_AU_SM:
                                try{
                                    AutomehanicarSmena as2=(AutomehanicarSmena) zahtev.getParam();
                                    controller.Controller.getInstance().obrisiAuSm(as2);
                                    odgovor.setOdgovor(null);
                                }catch(Exception e){
                                    odgovor.setOdgovor(e);
                                }
                            break;
                            
                            case UCITAJ_AU_SM:
                                List<AutomehanicarSmena> listaAuSm=controller.Controller.getInstance().ucitajAuSm();
                                System.out.println("KLASA CLIENTHANDLER: "+listaAuSm);
                                odgovor.setOdgovor(listaAuSm);
                                break;
                            
                    default:
                        System.out.println("Operacija ne postoji!");
                }
                posiljalac.posalji(odgovor);
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
    }
    
    public void prekiniNit(){
        kraj=true;
        try {
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(ClientHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        interrupt();
    }
    
}
