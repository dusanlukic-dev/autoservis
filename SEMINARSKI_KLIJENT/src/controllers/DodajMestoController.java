/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Mesto;
import forme.DodajMestoForma;
import forme.ModForme;
import static forme.ModForme.DODAJ;
import static forme.ModForme.IZMENI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class DodajMestoController {
    private final DodajMestoForma dmf;

    public DodajMestoController(DodajMestoForma dmf) {
        this.dmf = dmf;
        addActionListener();
    }
     public void otvoriFormu(ModForme mod) {
        pripremiFormu(mod);
        dmf.setLocationRelativeTo(null);
        dmf.setVisible(true);
    }

    private void addActionListener() {
        dmf.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

            private void dodaj(ActionEvent e) {
                String naziv=dmf.getjTextFieldNazivMesta().getText().trim();
                if(naziv==null || naziv.isEmpty()){
                    JOptionPane.showMessageDialog(dmf, 
                        "Naziv mesta ne sme biti prazan.");
                    return;
                }
                Mesto m=new Mesto(-1,naziv);
                try{
                    komunikacija.Komunikacija.getInstance().dodajMesto(m);
                    JOptionPane.showMessageDialog(dmf, "Sistem je kreirao mesto.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dmf.dispose();
                }
                catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(dmf, "Sistem ne moze da kreira mesto.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        dmf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    izmeni(e);
                } catch (Exception ex) {
                    Logger.getLogger(DodajMestoController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            private void izmeni(ActionEvent e) throws Exception {
                int id=Integer.parseInt(dmf.getjTextFieldId().getText().trim());
                String naziv=dmf.getjTextFieldNazivMesta().getText().trim();
                if(naziv==null || naziv.isEmpty()){
                    JOptionPane.showMessageDialog(dmf, 
                        "Naziv mesta ne sme biti prazan.");
                    return;
                }
                Mesto m=new Mesto(id,naziv);
                try{
                    komunikacija.Komunikacija.getInstance().azurirajMesto(m);
                    JOptionPane.showMessageDialog(dmf, "Sistem je zapamtio mesto.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dmf.dispose();
                }
                catch(Exception ex){
                     ex.printStackTrace();
                    JOptionPane.showMessageDialog(dmf, "Sistem ne moze da zapamti mesto.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void pripremiFormu(ModForme mod) {
        
        switch (mod) {
            case DODAJ:
                dmf.getjTextFieldId().setEnabled(false);
                dmf.getjTextFieldId().setVisible(false);
                dmf.getjLabelId().setVisible(false);
                dmf.getjButtonAzuriraj().setVisible(false);
                dmf.getjButtonDodaj().setVisible(true);
                dmf.getjButtonDodaj().setEnabled(true);
                break;
            case IZMENI:
                dmf.getjTextFieldId().setEnabled(false); //ne moze da menja id
                dmf.getjButtonDodaj().setVisible(false);
                dmf.getjButtonAzuriraj().setVisible(true);
                dmf.getjButtonAzuriraj().setEnabled(true);
                
                Mesto m=(Mesto) kordinator.Kordinator.getInstance().vratiParam("mesto");
                dmf.getjTextFieldId().setText(m.getIdMesto()+"");
                dmf.getjTextFieldNazivMesta().setText(m.getNazivMesta());
                
                break;
            default:
                throw new AssertionError();
        }
    }
}
