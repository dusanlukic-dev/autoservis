/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Mesto;
import domen.TipUsluge;
import domen.VlasnikVozila;
import forme.DodajTipUslugeForma;
import forme.DodajVlasnikaVozilaForma;
import forme.ModForme;
import static forme.ModForme.DODAJ;
import static forme.ModForme.IZMENI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class DodajTipUslugeController {
    private final DodajTipUslugeForma dtuf;

    public DodajTipUslugeController(DodajTipUslugeForma dtuf) {
        this.dtuf = dtuf;
        addActionListener();
    }
     public void otvoriFormu(ModForme mod) {
        pripremiFormu(mod);
        dtuf.setLocationRelativeTo(null);
        dtuf.setVisible(true);
    }

    private void addActionListener() {
        dtuf.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

            private void dodaj(ActionEvent e) {
                String naziv = dtuf.getjTextFieldNazivUsluge().getText().trim();
                String sCena = dtuf.getjTextFieldCena().getText().trim();
                if (naziv.isEmpty()) {
                    JOptionPane.showMessageDialog(dtuf, "Naziv usluge ne sme biti prazan.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double cena;
                try {
                    cena = Double.parseDouble(sCena);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dtuf, "Cena mora biti broj.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (cena <= 0) {
                    JOptionPane.showMessageDialog(dtuf, "Cena mora biti veca od 0.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                TipUsluge tu=new TipUsluge(-1,naziv,cena);
                try{
                    komunikacija.Komunikacija.getInstance().dodajTipUsluge(tu);
                    JOptionPane.showMessageDialog(dtuf, "Sistem je kreirao tip usluge.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dtuf.dispose();
                }
                catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(dtuf, "Sistem ne moze da kreira tip usluge.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        dtuf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izmeni(e);
            }
            private void izmeni(ActionEvent e) {
                int id=Integer.parseInt(dtuf.getjTextFieldId().getText().trim());
                String naziv = dtuf.getjTextFieldNazivUsluge().getText().trim();
                String sCena = dtuf.getjTextFieldCena().getText().trim();
                if (naziv.isEmpty()) {
                    JOptionPane.showMessageDialog(dtuf, "Naziv usluge ne sme biti prazan.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double cena;
                try {
                    cena = Double.parseDouble(sCena);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dtuf, "Cena mora biti broj.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (cena <= 0) {
                    JOptionPane.showMessageDialog(dtuf, "Cena mora biti veca od 0.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                TipUsluge tu=new TipUsluge(id,naziv,cena);
                try{
                    komunikacija.Komunikacija.getInstance().azurirajTipUsluge(tu);
                    JOptionPane.showMessageDialog(dtuf, "Sistem je zapamtio tip usluge.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dtuf.dispose();
                }
                catch(Exception ex){
                    JOptionPane.showMessageDialog(dtuf, "Sistem ne moze da zapamti tip usluge.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void pripremiFormu(ModForme mod) {
        switch (mod) {
            case DODAJ:
                dtuf.getjTextFieldId().setEnabled(false);
                dtuf.getjTextFieldId().setVisible(false);
                dtuf.getjLabelId().setVisible(false);
                dtuf.getjButtonAzuriraj().setVisible(false);
                dtuf.getjButtonDodaj().setVisible(true);
                dtuf.getjButtonDodaj().setEnabled(true);
                break;
            case IZMENI:
                dtuf.getjTextFieldId().setEnabled(false); //ne moze da menja id
                dtuf.getjButtonDodaj().setVisible(false);
                dtuf.getjButtonAzuriraj().setVisible(true);
                dtuf.getjButtonAzuriraj().setEnabled(true);
                
                TipUsluge tu=(TipUsluge) kordinator.Kordinator.getInstance().vratiParam("tipusluge");
                dtuf.getjTextFieldId().setText(tu.getIdTipUsluge()+"");
                dtuf.getjTextFieldNazivUsluge().setText(tu.getNazivUsluge());
                dtuf.getjTextFieldCena().setText(tu.getCena()+"");
                break;
            default:
                throw new AssertionError();
        }
    }

    
}
