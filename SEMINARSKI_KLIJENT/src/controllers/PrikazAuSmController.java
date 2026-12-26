/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Automehanicar;
import domen.AutomehanicarSmena;
import domen.Mesto;
import domen.Smena;
import forme.PrikazAuSmForma;
import forme.PrikazAutomehanicaraForma;
import forme.model.ModelTabeleAuSm;
import forme.model.ModelTabeleAutomehanicar;
import forme.model.ModelTabeleSmene;
import forme.model.ModelTabeleVlasnici;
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
public class PrikazAuSmController {
    private final PrikazAuSmForma pasf;

    public PrikazAuSmController(PrikazAuSmForma pasf) {
        this.pasf = pasf;
        addActionListener();
    }
    
    private void addActionListener(){
        pasf.addDugmeObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=pasf.getjTableAuSm().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(pasf, "Sistem ne moze da obrise smenu za automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleAuSm mtas=(ModelTabeleAuSm) pasf.getjTableAuSm().getModel();
                    AutomehanicarSmena as=(AutomehanicarSmena) mtas.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiAuSm(as);
                        JOptionPane.showMessageDialog(pasf, "Sistem je obrisao smenu za automehanicara.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();//osvezavanje tabele
                    }
                    catch(Exception ex){
                        JOptionPane.showMessageDialog(pasf, "Sistem ne moze da obrise automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        pasf.addDugmeAzurirajActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=pasf.getjTableAuSm().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(pasf, "Sistem ne moze da zapamti smenu za automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleAuSm mtas=(ModelTabeleAuSm) pasf.getjTableAuSm().getModel();
                    AutomehanicarSmena as=(AutomehanicarSmena) mtas.getLista().get(red);
                    kordinator.Kordinator.getInstance().dodajParam("automehanicarsmena", as);
                    kordinator.Kordinator.getInstance().otvoriIzmeniAuSmFormu();
                    
                }
            }
        });
        
        pasf.addDugmePretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String datumString=pasf.getjTextFieldDatumSmene().getText().trim();
                LocalDate datum=null;
                if(!datumString.isEmpty()){
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                    datum = LocalDate.parse(datumString, formatter);
                }
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
//                datum = LocalDate.parse(datumString, formatter);
                Automehanicar a=(Automehanicar) pasf.getjComboBoxAutomehanicari().getSelectedItem();
                Smena s=(Smena) pasf.getjComboBoxSmene().getSelectedItem();
                
                ModelTabeleAuSm mtas=(ModelTabeleAuSm) pasf.getjTableAuSm().getModel();
                mtas.pretrazi(a, s, datum);
            }
        });
        
        pasf.addDugmeResetujPretraguActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
                pasf.getjComboBoxAutomehanicari().setSelectedIndex(0);
                pasf.getjComboBoxSmene().setSelectedIndex(0);
                pasf.getjTextFieldDatumSmene().setText("");
            }
        });
    }
    
    public void otvoriFormu() {
        pripremiFormu();
        pasf.setLocationRelativeTo(null);
        pasf.setVisible(true);
    }

    private void pripremiFormu() {
        pasf.getjComboBoxAutomehanicari().removeAllItems();
        List<Automehanicar> automehanicari = komunikacija.Komunikacija.getInstance().ucitajAutomehanicare();
        automehanicari.add(0, null);
        System.out.println("AUTOMEHANICARI: "+automehanicari);
        for(Automehanicar a:automehanicari){
            pasf.getjComboBoxAutomehanicari().addItem(a);
        }
        
        pasf.getjComboBoxSmene().removeAllItems();
        List<Smena> smene = komunikacija.Komunikacija.getInstance().ucitajSmene();
        smene.add(0, null);
        System.out.println("SMENE: "+smene);
        for(Smena s:smene){
            pasf.getjComboBoxSmene().addItem(s);
        }
        
        List<AutomehanicarSmena> listaAuSm=komunikacija.Komunikacija.getInstance().ucitajAuSm();
        ModelTabeleAuSm mtas=new ModelTabeleAuSm(listaAuSm);
        pasf.getjTableAuSm().setModel(mtas);
    }
    
    public void osveziFormu() {
        pripremiFormu();
    }
}
