/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.StavkaRacuna;
import domen.TipUsluge;
import forme.nepotebno.DodajStavkuForma;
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
public class DodajStavkuController {
    private final DodajStavkuForma dsf;

    public DodajStavkuController(DodajStavkuForma dsf) {
        this.dsf = dsf;
        addActionListener();
    }
     public void otvoriFormu(ModForme mod) {
        pripremiFormu(mod);
        dsf.setLocationRelativeTo(null);
        dsf.setVisible(true);
    }

    private void addActionListener() {
//        dsf.dodajAddActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                dodaj(e);
//            }

//            private void dodaj(ActionEvent e) {
//                String ime=dvf.getjTextFieldIme().getText().trim();
//                String prezime=dvf.getjTextFieldPrezime().getText().trim();
//                String brojTelefona=dvf.getjTextFieldTelefon().getText().trim();
//                Mesto mesto=(Mesto) dvf.getjComboBoxMesto().getSelectedItem();
//                VlasnikVozila v=new VlasnikVozila(-1, ime, prezime, brojTelefona, mesto);
//                try{
//                    komunikacija.Komunikacija.getInstance().dodajVlasnika(v);
//                    JOptionPane.showMessageDialog(dvf, "Sistem je kreirao vlasnika vozila.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
//                    dvf.dispose();
//                }
//                catch(Exception ex){
//                    JOptionPane.showMessageDialog(dvf, "Sistem ne moze da kreira vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
//                }
//            }
//        });
        dsf.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                izmeni(e);
            }
            private void izmeni(ActionEvent e) {
                int id=Integer.parseInt(dsf.getjTextFieldIDRacun().getText().trim());
                int rb=Integer.parseInt(dsf.getjTextFieldRB().getText().trim());
                int kolicina=Integer.parseInt(dsf.getjTextFieldKolicina().getText().trim());
                double cena=Double.parseDouble(dsf.getjTextFieldCenaUsluge().getText().trim());
                TipUsluge tipUsluge=(TipUsluge) dsf.getjComboBoxTipUsluge().getSelectedItem();
                StavkaRacuna sr=new StavkaRacuna(rb, id, kolicina, cena, tipUsluge);
                try{
                    komunikacija.Komunikacija.getInstance().azurirajStavku(sr);
        //            kordinator.Kordinator.getInstance().osveziRacuneFormu();

        //            kordinator.Kordinator.getInstance().osveziRacuneFormu();
                    JOptionPane.showMessageDialog(dsf, "Sistem je zapamtio stavku.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
        //            kordinator.Kordinator.getInstance().osveziFormu();
                    dsf.dispose();
                }
                catch(Exception ex){
                    JOptionPane.showMessageDialog(dsf, "Sistem ne moze da zapamti stavku.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });
    }

    public void pripremiFormu(ModForme mod) {
        dsf.getjComboBoxTipUsluge().removeAllItems();
        List<TipUsluge> tipoviUsluge = komunikacija.Komunikacija.getInstance().ucitajTipoveUsluge();
        System.out.println("Tipovi usluge: "+tipoviUsluge);
        for(TipUsluge tu:tipoviUsluge){
            dsf.getjComboBoxTipUsluge().addItem(tu);
        }
        switch (mod) {
            case DODAJ:
                dsf.getjTextFieldIDRacun().setEnabled(false);
                dsf.getjTextFieldIDRacun().setVisible(false);
                dsf.getjLabelIDRacun().setVisible(false);
                dsf.getjTextFieldRB().setEnabled(false);
                dsf.getjButtonIzmeni().setVisible(false);
                dsf.getjButtonKreiraj().setVisible(true);
                dsf.getjButtonKreiraj().setEnabled(true);
                break;
            case IZMENI:
                dsf.getjTextFieldIDRacun().setEnabled(false); //ne moze da menja id
                dsf.getjTextFieldRB().setEnabled(false);
                dsf.getjButtonKreiraj().setVisible(false);
                dsf.getjButtonIzmeni().setVisible(true);
                dsf.getjButtonIzmeni().setEnabled(true);
                
                StavkaRacuna sr=(StavkaRacuna) kordinator.Kordinator.getInstance().vratiParam("stavka_za_izmenu");
                dsf.getjTextFieldIDRacun().setText(sr.getIdRacun()+"");
                dsf.getjTextFieldRB().setText(sr.getRb()+"");
                dsf.getjTextFieldKolicina().setText(sr.getKolicina()+"");
                dsf.getjTextFieldCenaUsluge().setText(sr.getCenaUsluge()+"");
                dsf.getjComboBoxTipUsluge().setSelectedItem(sr.getTipUsluge());
                
                break;
            default:
                throw new AssertionError();
        }
    }
}
