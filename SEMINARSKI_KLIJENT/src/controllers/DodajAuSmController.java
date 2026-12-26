/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Automehanicar;
import domen.AutomehanicarSmena;
import domen.Mesto;
import domen.Smena;
import forme.DodajAuSmForma;
import forme.ModForme;
import static forme.ModForme.DODAJ;
import static forme.ModForme.IZMENI;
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
public class DodajAuSmController {
    private final DodajAuSmForma dasf;

    public DodajAuSmController(DodajAuSmForma dasf) {
        this.dasf = dasf;
        addActionListener();
    }
     public void otvoriFormu(ModForme mod) {
        pripremiFormu(mod);
        dasf.setLocationRelativeTo(null);
        dasf.setVisible(true);
    }

    private void addActionListener() {
        dasf.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

            private void dodaj(ActionEvent e) {
                Automehanicar a=(Automehanicar) dasf.getjComboBoxAutomehanicari().getSelectedItem();
                Smena s=(Smena) dasf.getjComboBoxSmene().getSelectedItem();
                String datumString=dasf.getjTextFieldDatumSmene().getText().trim();
                if (datumString == null || datumString.isEmpty()) {
//                    JOptionPane.showMessageDialog(dasf, "Datum smene mora biti unet!");
                      JOptionPane.showMessageDialog(dasf, "Nisu svi podaci uneti!");
                    return;
                }
                LocalDate datum=null;
                try {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                    datum = LocalDate.parse(datumString, formatter);
                } catch (Exception ex) {
//                  JOptionPane.showMessageDialog(dasf, "Datum mora biti u formatu dd.MM.yyyy.");
                    JOptionPane.showMessageDialog(dasf, "Nisu svi podaci uneti.");
                    return;
                }
                AutomehanicarSmena as=new AutomehanicarSmena(-1,datum,a,s);
                try{
                    komunikacija.Komunikacija.getInstance().dodajAuSm(as);
                    JOptionPane.showMessageDialog(dasf, "Sistem je kreirao smenu za automehanicara.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dasf.dispose();
                }
                catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(dasf, "Sistem ne moze da kreira smenu za automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        dasf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izmeni(e);
            }
            private void izmeni(ActionEvent e) {
                int id=Integer.parseInt(dasf.getjTextFieldIdAS().getText().trim());
                Automehanicar a=(Automehanicar) dasf.getjComboBoxAutomehanicari().getSelectedItem();
                Smena s=(Smena) dasf.getjComboBoxSmene().getSelectedItem();
                String datumString=dasf.getjTextFieldDatumSmene().getText().trim();
                if (datumString == null || datumString.isEmpty()) {
                    JOptionPane.showMessageDialog(dasf, "Datum smene mora biti unet!");
                    return;
                }
                LocalDate datum=null;
                try {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                    datum = LocalDate.parse(datumString, formatter);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dasf, 
                        "Datum mora biti u formatu dd.MM.yyyy.");
                    return;
                }
                AutomehanicarSmena as=new AutomehanicarSmena(id,datum,a,s);
                try{
                    komunikacija.Komunikacija.getInstance().azurirajAutSm(as);
                    JOptionPane.showMessageDialog(dasf, "Sistem je zapamtio smenu za automehanicara.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    dasf.dispose();
                }
                catch(Exception ex){
                     ex.printStackTrace();
                    JOptionPane.showMessageDialog(dasf, "Sistem ne moze da zapamti smenu za automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void pripremiFormu(ModForme mod) {
        dasf.getjComboBoxAutomehanicari().removeAllItems();
        List<Automehanicar> automehanicari = komunikacija.Komunikacija.getInstance().ucitajAutomehanicare();
        System.out.println("AUTOMEHANICARI: "+automehanicari);
        for(Automehanicar a:automehanicari){
            dasf.getjComboBoxAutomehanicari().addItem(a);
        }
        
        dasf.getjComboBoxSmene().removeAllItems();
        List<Smena> smene = komunikacija.Komunikacija.getInstance().ucitajSmene();
        System.out.println("SMENE: "+smene);
        for(Smena s:smene){
            dasf.getjComboBoxSmene().addItem(s);
        }
        
        switch (mod) {
            case DODAJ:
                dasf.getjTextFieldIdAS().setEnabled(false);
                dasf.getjTextFieldIdAS().setVisible(false);
                dasf.getjLabelIdAS().setVisible(false);
                dasf.getjButtonAzuriraj().setVisible(false);
                dasf.getjButtonDodaj().setVisible(true);
                dasf.getjButtonDodaj().setEnabled(true);
                break;
            case IZMENI:
                dasf.getjTextFieldIdAS().setEnabled(false); //ne moze da menja id
                dasf.getjButtonDodaj().setVisible(false);
                dasf.getjButtonAzuriraj().setVisible(true);
                dasf.getjButtonAzuriraj().setEnabled(true);
                
                AutomehanicarSmena as=(AutomehanicarSmena) kordinator.Kordinator.getInstance().vratiParam("automehanicarsmena");
                dasf.getjTextFieldIdAS().setText(as.getIdAS()+"");
                dasf.getjComboBoxAutomehanicari().setSelectedItem(as.getAutomehanicar());
                dasf.getjComboBoxSmene().setSelectedItem(as.getSmena());
                LocalDate datum=as.getDatumSmene();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                String datumString=datum.format(formatter);
                dasf.getjTextFieldDatumSmene().setText(datumString);
                break;
            default:
                throw new AssertionError();
        }
    }
}
