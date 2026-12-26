/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Automehanicar;
import forme.DodajAutomehanicaraForma;
import forme.ModForme;
import static forme.ModForme.DODAJ;
import static forme.ModForme.IZMENI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class DodajAutomehanicaraController {
    private final DodajAutomehanicaraForma daf;

    public DodajAutomehanicaraController(DodajAutomehanicaraForma daf) {
        this.daf = daf;
        addActionListener();
    }
     public void otvoriFormu(ModForme mod) {
        pripremiFormu(mod);
        daf.setLocationRelativeTo(null);
        daf.setVisible(true);
    }

    private void addActionListener() {
        daf.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

            private void dodaj(ActionEvent e) {
                String ime=daf.getjTextFieldIme().getText().trim();
                String prezime=daf.getjTextFieldPrezime().getText().trim();
                String brojTelefona=daf.getjTextFieldTelefon().getText().trim();
                String email=daf.getjTextFieldEmail().getText().trim();
                String password=String.valueOf(daf.getjPasswordField().getPassword());
                String datumString=daf.getjTextFieldDatumZaposlenja().getText().trim();
                if (datumString == null || datumString.isEmpty()) {
                    JOptionPane.showMessageDialog(daf, "Datum smene mora biti unet!");
                    return;
                }
                LocalDate datum=null;
                try {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                    datum = LocalDate.parse(datumString, formatter);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(daf, 
                        "Datum mora biti u formatu dd.MM.yyyy.");
                    return;
                }
                Automehanicar a=new Automehanicar(-1,ime,prezime,brojTelefona,email,datum,password);
                try{
                    komunikacija.Komunikacija.getInstance().dodajAutomehanicara(a);
                    JOptionPane.showMessageDialog(daf, "Sistem je kreirao automehanicara.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    daf.dispose();
                }
                catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(daf, "Sistem ne moze da kreira automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        daf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izmeni(e);
            }
            private void izmeni(ActionEvent e) {
                int id=Integer.parseInt(daf.getjTextFieldId().getText().trim());
                String ime=daf.getjTextFieldIme().getText().trim();
                String prezime=daf.getjTextFieldPrezime().getText().trim();
                String brojTelefona=daf.getjTextFieldTelefon().getText().trim();
                String email=daf.getjTextFieldEmail().getText().trim();
                String datumString=daf.getjTextFieldDatumZaposlenja().getText().trim();
                if (datumString == null || datumString.isEmpty()) {
                    JOptionPane.showMessageDialog(daf, "Datum smene mora biti unet!");
                    return;
                }
                LocalDate datum=null;
                try {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                    datum = LocalDate.parse(datumString, formatter);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(daf, 
                        "Datum mora biti u formatu dd.MM.yyyy.");
                    return;
                }
                String pass=String.valueOf(daf.getjPasswordField().getPassword());
                Automehanicar a=new Automehanicar(id,ime,prezime,brojTelefona,email,datum,pass);
                try{
                    komunikacija.Komunikacija.getInstance().azurirajAutomehanicara(a);
                    JOptionPane.showMessageDialog(daf, "Sistem je zapamtio automehanicara.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    daf.dispose();
                }
                catch(Exception ex){
                     ex.printStackTrace();
                    JOptionPane.showMessageDialog(daf, "Sistem ne moze da zapamti automehanicara.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void pripremiFormu(ModForme mod) {
        
        switch (mod) {
            case DODAJ:
                daf.getjTextFieldId().setEnabled(false);
                daf.getjTextFieldId().setVisible(false);
                daf.getjLabelId().setVisible(false);
                daf.getjButtonAzuriraj().setVisible(false);
                daf.getjButtonDodaj().setVisible(true);
                daf.getjButtonDodaj().setEnabled(true);
                break;
            case IZMENI:
                daf.getjTextFieldId().setEnabled(false); //ne moze da menja id
                daf.getjButtonDodaj().setVisible(false);
                daf.getjButtonAzuriraj().setVisible(true);
                daf.getjButtonAzuriraj().setEnabled(true);
                
                Automehanicar a=(Automehanicar) kordinator.Kordinator.getInstance().vratiParam("automehanicar");
                daf.getjTextFieldIme().setText(a.getIme());
                daf.getjTextFieldPrezime().setText(a.getPrezime());
                daf.getjTextFieldTelefon().setText(a.getBrojTelefona());
                daf.getjTextFieldId().setText(a.getIdAutomehanicar()+"");
                daf.getjTextFieldEmail().setText(a.getEmail());
                LocalDate datum=a.getDatumZaposlenja();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                String datumString=datum.format(formatter);
                daf.getjTextFieldDatumZaposlenja().setText(datumString);
                daf.getjPasswordField().setText(a.getPassword());
                break;
            default:
                throw new AssertionError();
        }
    }
}
