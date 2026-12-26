/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Automehanicar;
import forme.PrikazAutomehanicaraForma;
import forme.model.ModelTabeleAutomehanicar;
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
public class PrikazAutomehanicaraController {
    private final PrikazAutomehanicaraForma paf;

    public PrikazAutomehanicaraController(PrikazAutomehanicaraForma paf) {
        this.paf = paf;
        addActionListener();
    }
    
    private void addActionListener(){
        paf.addDugmeObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=paf.getjTableAutomehanicari().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(paf, "Sistem ne moze da obrise automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleAutomehanicar mta=(ModelTabeleAutomehanicar) paf.getjTableAutomehanicari().getModel();
                    Automehanicar a=(Automehanicar) mta.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiAutomehanicara(a);
                        JOptionPane.showMessageDialog(paf, "Sistem je obrisao automehanicara.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();//osvezavanje tabele
                    }
                    catch(Exception ex){
                        JOptionPane.showMessageDialog(paf, "Sistem ne moze da obrise automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        paf.addDugmeAzurirajActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=paf.getjTableAutomehanicari().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(paf, "Sistem ne moze da zapamti automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleAutomehanicar mta=(ModelTabeleAutomehanicar) paf.getjTableAutomehanicari().getModel();
                    Automehanicar a=(Automehanicar) mta.getLista().get(red);
                    kordinator.Kordinator.getInstance().dodajParam("automehanicar", a);
                    kordinator.Kordinator.getInstance().otvoriIzmeniAutomehanicaraFormu();
                    
                }
            }
        });
        
        paf.addDugmePretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime=paf.getjTextFieldIme().getText().trim();
                String prezime=paf.getjTextFieldPrezime().getText().trim();
                String brojTelefona=paf.getjTextFieldTelefon().getText().trim();
                String email=paf.getjTextFieldEmail().getText().trim();
        //        String password=String.valueOf(paf.getjPasswordField().getPassword());
                
                
                ModelTabeleAutomehanicar mta=(ModelTabeleAutomehanicar) paf.getjTableAutomehanicari().getModel();
                mta.pretrazi(ime,prezime,brojTelefona,email);
            }
        });
        
        paf.addDugmeResetujPretraguActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
    }
    
    public void otvoriFormu() {
        pripremiFormu();
        paf.setLocationRelativeTo(null);
        paf.setVisible(true);
    }

    private void pripremiFormu() {
        List<Automehanicar> automehanicari=komunikacija.Komunikacija.getInstance().ucitajAutomehanicare();
        ModelTabeleAutomehanicar mta=new ModelTabeleAutomehanicar(automehanicari);
        paf.getjTableAutomehanicari().setModel(mta);
    }
    
    public void osveziFormu() {
        pripremiFormu();
    }
}
