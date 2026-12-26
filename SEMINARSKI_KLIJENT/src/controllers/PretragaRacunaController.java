/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Automehanicar;
import domen.AutomehanicarSmena;
import domen.Racun;
import domen.Smena;
import domen.VlasnikVozila;
import forme.PretragaRacunaForma;
import forme.PrikazAuSmForma;
import forme.model.ModelTabeleAuSm;
import forme.model.ModelTabeleRacuni;
import forme.model.ModelTabeleRacuni1;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class PretragaRacunaController {
     private final PretragaRacunaForma prf;

    public PretragaRacunaController(PretragaRacunaForma prf) {
        this.prf = prf;
        addActionListener();
    }
    
    private void addActionListener(){
        
        
        prf.addDugmePretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String status=prf.getjTextFieldStatus().getText().trim();
                String datumString=prf.getjTextFieldDatum().getText().trim();
                LocalDate datum=null;
                if(!datumString.isEmpty()){
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                    datum = LocalDate.parse(datumString, formatter);
                }
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
//                datum = LocalDate.parse(datumString, formatter);
                Automehanicar a=(Automehanicar) prf.getjComboBoxAutomehanicar().getSelectedItem();
                VlasnikVozila v=(VlasnikVozila) prf.getjComboBoxVlasnikVozila().getSelectedItem();
                
                ModelTabeleRacuni1 mtr1=(ModelTabeleRacuni1) prf.getjTableRacuni().getModel();
                mtr1.pretrazi(status,a, v, datum);
                if (mtr1.getLista().isEmpty()) {
                JOptionPane.showMessageDialog(
                    prf,
                    "Sistem ne moze da pronađe racune po zadatim kriterijumima.",
                    "GRESKA",
                    JOptionPane.ERROR_MESSAGE);
                }
                else{
                   JOptionPane.showMessageDialog(
                    prf,
                    "Sistem je nasao racune po zadatim kriterijumima.",
                    "USPESNO",
                    JOptionPane.INFORMATION_MESSAGE);
                } 
            }
        });
        
        prf.addDugmeResetujPretraguActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
                prf.getjTextFieldStatus().setText("");
                prf.getjComboBoxAutomehanicar().setSelectedIndex(0);
                prf.getjComboBoxVlasnikVozila().setSelectedIndex(0);
                prf.getjTextFieldDatum().setText("");
            }
        });
    }
    
    public void otvoriFormu() {
        pripremiFormu();
        prf.setLocationRelativeTo(null);
        prf.setVisible(true);
    }

    private void pripremiFormu() {
        prf.getjComboBoxVlasnikVozila().removeAllItems();
        List<VlasnikVozila> vlasnici = komunikacija.Komunikacija.getInstance().ucitajVlasnikeVozila();
        vlasnici.add(0, null);
        System.out.println("VLASNICI: "+vlasnici);
        for(VlasnikVozila v:vlasnici){
            prf.getjComboBoxVlasnikVozila().addItem(v);
        }
        prf.getjComboBoxAutomehanicar().removeAllItems();
        List<Automehanicar> automehanicari = komunikacija.Komunikacija.getInstance().ucitajAutomehanicare();
        automehanicari.add(0, null);
        System.out.println("AUTOMEHANICARI: "+automehanicari);
        for(Automehanicar a:automehanicari){
            prf.getjComboBoxAutomehanicar().addItem(a);
        }
        
        List<Racun> racuni=komunikacija.Komunikacija.getInstance().ucitajRacune();
        ModelTabeleRacuni1 mtr1=new ModelTabeleRacuni1(racuni);
        prf.getjTableRacuni().setModel(mtr1);
    }
    
    public void osveziFormu() {
        pripremiFormu();
    }
}
