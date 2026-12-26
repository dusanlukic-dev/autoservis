/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Mesto;
import domen.VlasnikVozila;
import forme.DodajVlasnikaVozilaForma;
import forme.ModForme;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class DodajVlasnikaController {
    private final DodajVlasnikaVozilaForma dvf;

    public DodajVlasnikaController(DodajVlasnikaVozilaForma dvf) {
        this.dvf = dvf;
        addActionListener();
    }
     public void otvoriFormu(ModForme mod) {
        pripremiFormu(mod);
        dvf.setLocationRelativeTo(null);
        dvf.setVisible(true);
    }

    private void addActionListener() {
        dvf.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

            private void dodaj(ActionEvent e) {
                String ime=dvf.getjTextFieldIme().getText().trim();
                String prezime=dvf.getjTextFieldPrezime().getText().trim();
                String brojTelefona=dvf.getjTextFieldTelefon().getText().trim();
                Mesto mesto=(Mesto) dvf.getjComboBoxMesto().getSelectedItem();
                if (ime.isEmpty()) {
//                    JOptionPane.showMessageDialog(dvf, "Ime ne sme biti prazno.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    JOptionPane.showMessageDialog(dvf, "Sistem ne moze da kreira vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (prezime.isEmpty()) {
//                    JOptionPane.showMessageDialog(dvf, "Prezime ne sme biti prazno.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    JOptionPane.showMessageDialog(dvf, "Sistem ne moze da kreira vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!brojTelefona.matches("\\d{9,14}")) {
//                    JOptionPane.showMessageDialog(dvf, "Broj telefona mora imati samo cifre i biti duzine između 9 i 14.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    JOptionPane.showMessageDialog(dvf, "Sistem ne moze da kreira vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                VlasnikVozila v=new VlasnikVozila(-1, ime, prezime, brojTelefona, mesto);
                try{
                    komunikacija.Komunikacija.getInstance().dodajVlasnika(v);
                    JOptionPane.showMessageDialog(dvf, "Sistem je zapamtio vlasnika vozila.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dvf.dispose();
                }
                catch(Exception ex){
                    JOptionPane.showMessageDialog(dvf, "Sistem ne moze da zapamti vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        dvf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izmeni(e);
            }
            private void izmeni(ActionEvent e) {
                int id=Integer.parseInt(dvf.getjTextFieldId().getText().trim());
                String ime=dvf.getjTextFieldIme().getText().trim();
                String prezime=dvf.getjTextFieldPrezime().getText().trim();
                String brojTelefona=dvf.getjTextFieldTelefon().getText().trim();
                Mesto mesto=(Mesto) dvf.getjComboBoxMesto().getSelectedItem();
                if (ime.isEmpty()) {
//                    JOptionPane.showMessageDialog(dvf, "Ime ne sme biti prazno.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    JOptionPane.showMessageDialog(dvf, "Nisu uneti svi podaci.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (prezime.isEmpty()) {
                    JOptionPane.showMessageDialog(dvf, "Nisu uneti svi podaci.", "GRESKA", JOptionPane.ERROR_MESSAGE);
//                    JOptionPane.showMessageDialog(dvf, "Prezime ne sme biti prazno.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!brojTelefona.matches("\\d{9,14}")) {
                    JOptionPane.showMessageDialog(dvf, "Nisu uneti svi podaci.", "GRESKA", JOptionPane.ERROR_MESSAGE);
//                    JOptionPane.showMessageDialog(dvf, "Broj telefona mora imati samo cifre i biti duzine između 9 i 14.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                VlasnikVozila v=new VlasnikVozila(id, ime, prezime, brojTelefona, mesto);
                try{
                    komunikacija.Komunikacija.getInstance().azurirajVlasnika(v);
                    JOptionPane.showMessageDialog(dvf, "Sistem je zapamtio vlasnika vozila.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dvf.dispose();
                }
                catch(Exception ex){
                    JOptionPane.showMessageDialog(dvf, "Sistem ne moze da zapamti vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void pripremiFormu(ModForme mod) {
        dvf.getjComboBoxMesto().removeAllItems();
        List<Mesto> mesta = komunikacija.Komunikacija.getInstance().ucitajMesta();
        System.out.println("MESTA: "+mesta);
        for(Mesto m:mesta){
            dvf.getjComboBoxMesto().addItem(m);
        }
        switch (mod) {
            case DODAJ:
                dvf.getjTextFieldId().setEnabled(false);
                dvf.getjTextFieldId().setVisible(false);
                dvf.getjLabelId().setVisible(false);
                dvf.getjButtonAzuriraj().setVisible(false);
                dvf.getjButtonDodaj().setVisible(true);
                dvf.getjButtonDodaj().setEnabled(true);
                break;
            case IZMENI:
                dvf.getjTextFieldId().setEnabled(false); //ne moze da menja id
                dvf.getjButtonDodaj().setVisible(false);
                dvf.getjButtonAzuriraj().setVisible(true);
                dvf.getjButtonAzuriraj().setEnabled(true);
                
                VlasnikVozila v=(VlasnikVozila) kordinator.Kordinator.getInstance().vratiParam("vlasnikvozila");
                dvf.getjTextFieldIme().setText(v.getIme());
                dvf.getjTextFieldPrezime().setText(v.getPrezime());
                dvf.getjTextFieldTelefon().setText(v.getBrojTelefona());
                dvf.getjTextFieldId().setText(v.getIdVlasnik()+"");
                dvf.getjComboBoxMesto().setSelectedItem(v.getMesto());
                break;
            default:
                throw new AssertionError();
        }
    }

    
}
