/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Automehanicar;
import domen.Mesto;
import forme.PrikazAutomehanicaraForma;
import forme.PrikazMestaForma;
import forme.model.ModelTabeleAutomehanicar;
import forme.model.ModelTabeleMesta;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class PrikazMestaController {
    private final PrikazMestaForma pmf;

    public PrikazMestaController(PrikazMestaForma pmf) {
        this.pmf = pmf;
        addActionListener();
    }
    
    private void addActionListener(){
        pmf.addDugmeObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=pmf.getjTableMesta().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(pmf, "Sistem ne moze da obrise mesto.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleMesta mtm=(ModelTabeleMesta) pmf.getjTableMesta().getModel();
                    Mesto m=(Mesto) mtm.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiMesto(m);
                        JOptionPane.showMessageDialog(pmf, "Sistem je obrisao mesto.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();//osvezavanje tabele
                    }
                    catch(Exception ex){
                        JOptionPane.showMessageDialog(pmf, "Sistem ne moze da obrise mesto.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        pmf.addDugmeAzurirajActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=pmf.getjTableMesta().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(pmf, "Sistem ne moze da zapamti mesto.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleMesta mtm=(ModelTabeleMesta) pmf.getjTableMesta().getModel();
                    Mesto m=(Mesto) mtm.getLista().get(red);
                    kordinator.Kordinator.getInstance().dodajParam("mesto", m);
                    kordinator.Kordinator.getInstance().otvoriIzmeniMestoFormu();
                    
                }
            }
        });
        
        pmf.addDugmePretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String naziv=pmf.getjTextFieldNazivMesta().getText().trim();
                
                ModelTabeleMesta mtm=(ModelTabeleMesta) pmf.getjTableMesta().getModel();
                mtm.pretrazi(naziv);
            }
        });
        
        pmf.addDugmeResetujPretraguActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
    }
    
    public void otvoriFormu() {
        pripremiFormu();
        pmf.setLocationRelativeTo(null);
        pmf.setVisible(true);
    }

    private void pripremiFormu() {
        List<Mesto> mesta=komunikacija.Komunikacija.getInstance().ucitajMesta();
        ModelTabeleMesta mtm=new ModelTabeleMesta(mesta);
        pmf.getjTableMesta().setModel(mtm);
    }
    
    public void osveziFormu() {
        pripremiFormu();
    }
}
