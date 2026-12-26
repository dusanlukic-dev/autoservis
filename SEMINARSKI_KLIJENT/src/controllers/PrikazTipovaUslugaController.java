/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Mesto;
import domen.TipUsluge;
import domen.VlasnikVozila;
import forme.ModForme;
import forme.PrikazTipovaUslugaForma;
import forme.PrikazVlasnikaForma;
import forme.model.ModelTabeleTipUsluge;
import forme.model.ModelTabeleVlasnici;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class PrikazTipovaUslugaController {
    private final PrikazTipovaUslugaForma ptuf;

    public PrikazTipovaUslugaController(PrikazTipovaUslugaForma ptuf) {
        this.ptuf = ptuf;
        addActionListener();
    }

    private void addActionListener() {
        ptuf.addDugmeObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=ptuf.getjTableTipoviUsluga().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(ptuf, "Sistem ne moze da obrise tip usluge.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleTipUsluge mttu=(ModelTabeleTipUsluge) ptuf.getjTableTipoviUsluga().getModel();
                    TipUsluge tu=(TipUsluge) mttu.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiTipUsluge(tu);
                        JOptionPane.showMessageDialog(ptuf, "Sistem je obrisao tip usluge.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();//osvezavanje tabele 
                    }
                    catch(Exception ex){
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(ptuf, "Sistem ne moze da obrise tip usluge.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        ptuf.addDugmeAzurirajActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=ptuf.getjTableTipoviUsluga().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(ptuf, "Sistem ne moze da zapamti tip usluge.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleTipUsluge mttu=(ModelTabeleTipUsluge) ptuf.getjTableTipoviUsluga().getModel();
                    TipUsluge tu=(TipUsluge) mttu.getLista().get(red);
                    kordinator.Kordinator.getInstance().dodajParam("tipusluge", tu);
                    kordinator.Kordinator.getInstance().otvoriIzmeniTipUslugeFormu();
                    
                }
            }
        });
        
        ptuf.addDugmePretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String naziv=ptuf.getjTextFieldNazivUsluge().getText().trim();
                String sCena = ptuf.getjTextFieldCena().getText().trim();
                Double cena = null;
                if (!sCena.isEmpty()) {
                    cena = Double.parseDouble(sCena);
                }
                
                ModelTabeleTipUsluge mttu=(ModelTabeleTipUsluge) ptuf.getjTableTipoviUsluga().getModel();
                mttu.pretrazi(naziv,cena);
            }
        });
        
        ptuf.addDugmeResetujPretraguActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
    }
    

    public void otvoriFormu(ModForme mod) {
        pripremiFormu();
        ptuf.setLocationRelativeTo(null);
        ptuf.setVisible(true);
    }

    public void pripremiFormu() {
        List<TipUsluge> usluge=komunikacija.Komunikacija.getInstance().ucitajTipoveUsluge();
        ModelTabeleTipUsluge mttu=new ModelTabeleTipUsluge(usluge);
        ptuf.getjTableTipoviUsluga().setModel(mttu);
    }

    public void osveziFormu() {
        pripremiFormu();
    }
    
}
