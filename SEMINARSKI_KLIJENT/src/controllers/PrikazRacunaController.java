/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Racun;
import domen.StavkaRacuna;
import domen.VlasnikVozila;
import forme.PrikazRacunaForma;
import forme.model.ModelTabeleRacuni;
import forme.model.ModelTabeleStavkeRacuna;
import forme.model.ModelTabeleVlasnici;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.Timer;

/**
 *
 * @author PC
 */
public class PrikazRacunaController {
     private final PrikazRacunaForma prf;
     
     

    public PrikazRacunaController(PrikazRacunaForma prf) {
        this.prf = prf;
        addActionListener();
        addMouseListener();
    }

    private void addActionListener() {
        prf.obrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=prf.getjTableRacuni().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(prf, "Sistem ne moze da obrise racun.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleRacuni mtr=(ModelTabeleRacuni) prf.getjTableRacuni().getModel();
                    Racun r=(Racun) mtr.getLista().get(red);
                    List<StavkaRacuna> stavke=komunikacija.Komunikacija.getInstance().ucitajStavke(r.getIdRacun());
                    r.setStavke(stavke);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiRacun(r);
                        JOptionPane.showMessageDialog(prf, "Sistem je obrisao racun.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();//osvezavanje tabele
                    }
                    catch(Exception ex){
                        JOptionPane.showMessageDialog(prf, "Sistem ne moze da obrise racun.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        prf.obrisiStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=prf.getjTableStavkeRacuna().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(prf, "Sistem ne moze da obrise stavku racuna.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleStavkeRacuna mtsr=(ModelTabeleStavkeRacuna) prf.getjTableStavkeRacuna().getModel();
                    StavkaRacuna sr=(StavkaRacuna) mtsr.getLista().get(red);
                    
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiStavku(sr);
                        JOptionPane.showMessageDialog(prf, "Sistem je obrisao stavku racuna.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    //    pripremiFormu();//osvezavanje tabele
                        mtsr.obrisiStavku(sr);
                    }
                    catch(Exception ex){
                        JOptionPane.showMessageDialog(prf, "Sistem ne moze da obrise stavku racuna.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
         prf.azurirajStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=prf.getjTableStavkeRacuna().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(prf, "Sistem ne moze da azurira stavku racuna.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleStavkeRacuna mtsr=(ModelTabeleStavkeRacuna) prf.getjTableStavkeRacuna().getModel();
                    StavkaRacuna sr=mtsr.getLista().get(red);
                    kordinator.Kordinator.getInstance().dodajParam("stavka_za_izmenu", sr);
                    if(sr==null){
                        JOptionPane.showMessageDialog(null,"Stavka nije prosleđena!");
                        return;
                    }
                    kordinator.Kordinator.getInstance().otvoriIzmeniStavkuFormu();
                    
                }
            }
        });
        
         prf.azurirajRacunAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=prf.getjTableRacuni().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(prf, "Sistem ne moze da nadje racun.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleRacuni mtr=(ModelTabeleRacuni) prf.getjTableRacuni().getModel();
                    Racun r=(Racun) mtr.getLista().get(red);
                    List<StavkaRacuna> stavke=komunikacija.Komunikacija.getInstance().ucitajStavke(r.getIdRacun());
                    r.setStavke(stavke);
                    kordinator.Kordinator.getInstance().dodajParam("racun_za_izmenu", r);
                    kordinator.Kordinator.getInstance().otvoriGlavnuFormu(forme.ModForme.IZMENI);
                
                    
                }
            }
        });
    }
    

    public void otvoriFormu() {
        pripremiFormu();
        prf.setLocationRelativeTo(null);
        prf.setVisible(true);
    }

    public void pripremiFormu() {
//        List<Racun> racuni=komunikacija.Komunikacija.getInstance().ucitajRacune();
//        ModelTabeleRacuni mtr=new ModelTabeleRacuni(racuni);
//        prf.getjTableRacuni().setModel(mtr);
//        
//        List<StavkaRacuna> stavke=new ArrayList<>();
//        System.out.println("PrikazRacunaController: "+stavke);
//        ModelTabeleStavkeRacuna mtsr=new ModelTabeleStavkeRacuna(stavke);
//        prf.getjTableStavkeRacuna().setModel(mtsr);
        List<Racun> racuni = komunikacija.Komunikacija.getInstance().ucitajRacune();
        for (Racun r : racuni) {
            List<StavkaRacuna> stavke = komunikacija.Komunikacija.getInstance().ucitajStavke(r.getIdRacun());
            r.setStavke(stavke);
        }
        
        ModelTabeleRacuni mtr = new ModelTabeleRacuni(racuni);
        prf.getjTableRacuni().setModel(mtr);
        }

    public void osveziFormu() {
        pripremiFormu();
    }

    private void addMouseListener() {
        prf.getjTableRacuni().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int red=prf.getjTableRacuni().getSelectedRow();
                if(red!=-1){
                    ModelTabeleRacuni mtr=(ModelTabeleRacuni) prf.getjTableRacuni().getModel();
                    Racun r=mtr.getLista().get(red);
                    List<StavkaRacuna> stavke=komunikacija.Komunikacija.getInstance().ucitajStavke(r.getIdRacun());
                    ModelTabeleStavkeRacuna mtsr=new ModelTabeleStavkeRacuna(stavke);
                    prf.getjTableStavkeRacuna().setModel(mtsr);
                    
                }
            }
            
        });
    }

    
    
}
