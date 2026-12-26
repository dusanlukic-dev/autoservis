/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Mesto;
import domen.Smena;
import forme.DodajMestoForma;
import forme.DodajSmenuForma;
import forme.ModForme;
import static forme.ModForme.DODAJ;
import static forme.ModForme.IZMENI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class DodajSmenuController {
    private final DodajSmenuForma dsf;

    public DodajSmenuController(DodajSmenuForma dsf) {
        this.dsf = dsf;
        addActionListener();
    }
     public void otvoriFormu(ModForme mod) {
        pripremiFormu(mod);
        dsf.setLocationRelativeTo(null);
        dsf.setVisible(true);
    }

    private void addActionListener() {
        dsf.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

            private void dodaj(ActionEvent e) {
                String naziv = dsf.getjTextFieldNazivSmene().getText().trim();
                String satnicaText = dsf.getjTextFieldSatnica().getText().trim();
                if (naziv.isEmpty()) {
//                    JOptionPane.showMessageDialog(dsf, "Naziv smene ne sme biti prazan.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    JOptionPane.showMessageDialog(dsf, "Sistem ne moze da zapamti smenu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double satnica;
                try {
                    satnica = Double.parseDouble(satnicaText);
                } catch (NumberFormatException ex) {
//                    JOptionPane.showMessageDialog(dsf, "Satnica mora biti broj.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    JOptionPane.showMessageDialog(dsf, "Sistem ne moze da zapamti smenu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (satnica <= 0) {           
       //             JOptionPane.showMessageDialog(dsf, "Satnica mora biti veca od 0.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    JOptionPane.showMessageDialog(dsf, "Sistem ne moze da zapamti smenu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                Smena s=new Smena(-1,naziv,satnica);
                try{
                    komunikacija.Komunikacija.getInstance().dodajSmenu(s);
                    JOptionPane.showMessageDialog(dsf, "Sistem je zapamtio smenu.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dsf.dispose();
                }
                catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(dsf, "Sistem ne moze da zapamti smenu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        dsf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izmeni(e);
            }
            private void izmeni(ActionEvent e) {
                int id=Integer.parseInt(dsf.getjTextFieldId().getText().trim());
                String naziv = dsf.getjTextFieldNazivSmene().getText().trim();
                String satnicaText = dsf.getjTextFieldSatnica().getText().trim();
                if (naziv.isEmpty()) {
                    JOptionPane.showMessageDialog(dsf, "Naziv smene ne sme biti prazan.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double satnica;
                try {
                    satnica = Double.parseDouble(satnicaText);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dsf, "Satnica mora biti broj.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (satnica <= 0) {
                    JOptionPane.showMessageDialog(dsf, "Satnica mora biti veca od 0.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Smena s=new Smena(id,naziv,satnica);
                try{
                    komunikacija.Komunikacija.getInstance().azurirajSmenu(s);
                    JOptionPane.showMessageDialog(dsf, "Sistem je zapamtio smenu.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dsf.dispose();
                }
                catch(Exception ex){
                     ex.printStackTrace();
                    JOptionPane.showMessageDialog(dsf, "Sistem ne moze da zapamti smenu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void pripremiFormu(ModForme mod) {
        
        switch (mod) {
            case DODAJ:
                dsf.getjTextFieldId().setEnabled(false);
                dsf.getjTextFieldId().setVisible(false);
                dsf.getjLabelId().setVisible(false);
                dsf.getjButtonAzuriraj().setVisible(false);
                dsf.getjButtonDodaj().setVisible(true);
                dsf.getjButtonDodaj().setEnabled(true);
                break;
            case IZMENI:
                dsf.getjTextFieldId().setEnabled(false); //ne moze da menja id
                dsf.getjButtonDodaj().setVisible(false);
                dsf.getjButtonAzuriraj().setVisible(true);
                dsf.getjButtonAzuriraj().setEnabled(true);
                
                Smena s=(Smena) kordinator.Kordinator.getInstance().vratiParam("smena");
                dsf.getjTextFieldId().setText(s.getIdSmena()+"");
                dsf.getjTextFieldNazivSmene().setText(s.getNazivSmena());
                dsf.getjTextFieldSatnica().setText(s.getSatnica()+"");
                
                break;
            default:
                throw new AssertionError();
        }
    }
}
