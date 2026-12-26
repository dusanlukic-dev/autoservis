/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Automehanicar;
import domen.Racun;
import domen.StavkaRacuna;
import domen.TipUsluge;
import domen.VlasnikVozila;
import forme.GlavnaForma;
import forme.ModForme;
import forme.model.ModelTabeleStavkeRacuna;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author PC
 */
public class GlavnaFormaController {
    private final GlavnaForma gf;
    
    public GlavnaFormaController(GlavnaForma gf) {
        this.gf = gf;
        addAcitonListeners();
    }

    private void addAcitonListeners() {
        gf.dodajStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

            private void dodaj(ActionEvent e) {
                TipUsluge tu=(TipUsluge) gf.getjComboBoxTipUsluge().getSelectedItem();
            //    double cenaUsluge=Double.parseDouble(gf.getjTextFieldCena().getText());
                double cenaUsluge=tu.getCena();
                gf.getjTextFieldCena().setText(String.valueOf(cenaUsluge));
                
                 String kolicinaText = gf.getjTextFieldKolicina().getText();
                 if (kolicinaText == null || kolicinaText.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(gf,
                            "Morate uneti kolicinu!",
                            "GRESKA",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int kolicina;

                try {
                    kolicina = Integer.parseInt(kolicinaText);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(gf,
                            "Kolicina mora biti ceo broj!",
                            "GRESKA",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (kolicina <= 0) {
                    JOptionPane.showMessageDialog(gf,
                            "Kolicina mora biti veca od 0!",
                            "GRESKA",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                StavkaRacuna sr=new StavkaRacuna();
                sr.setTipUsluge(tu);
                sr.setKolicina(kolicina);
                sr.setCenaUsluge(cenaUsluge);
                
                ModelTabeleStavkeRacuna mtsr=(ModelTabeleStavkeRacuna) gf.getjTableStavke().getModel();
                mtsr.dodajStavku(sr);
                
            }
        });
        
        gf.obrisiStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                obrisi(e);
            }

            private void obrisi(ActionEvent e) {
               int red=gf.getjTableStavke().getSelectedRow();
               if(red==-1){
                   JOptionPane.showMessageDialog(gf, "Sistem nije obrisao stavku racuna.", "GRESKA", JOptionPane.ERROR_MESSAGE);
               }
               else{
                   ModelTabeleStavkeRacuna mtsr=(ModelTabeleStavkeRacuna) gf.getjTableStavke().getModel();
                   StavkaRacuna sr=mtsr.getLista().get(red);
                   mtsr.obrisiStavku(sr);
                   JOptionPane.showMessageDialog(gf, "Sistem je obrisao stavku racuna .", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
               }
                
            }
        });
        
        gf.dodajRacunAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    dodaj(e);
                }catch(Exception ex){
                    Logger.getLogger(GlavnaFormaController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            private void dodaj(ActionEvent e) {
                try{
                    Racun r=new Racun();
                    String datumString=gf.getjTextFieldDatum().getText().trim();
//                    if (datumString == null || datumString.isEmpty()) {
//                        JOptionPane.showMessageDialog(gf, "Datum izdavanja mora biti unet!");
//                        return;
//                    }
                    LocalDate datum=null;
//                    try {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                        datum = LocalDate.parse(datumString, formatter);
//                    } catch (Exception ex) {
//                        JOptionPane.showMessageDialog(gf, 
//                            "Datum mora biti u formatu dd.MM.yyyy.");
//                        return;
//                    }
                    r.setDatumIzdavanja(datum);
                    
                    String status = gf.getjTextFieldStatus().getText();
//                    if (status == null || status.trim().isEmpty() || (!status.equalsIgnoreCase("aktivan")
//                        && !status.equalsIgnoreCase("obradjen")
//                        && !status.equalsIgnoreCase("storniran"))) {
//                        JOptionPane.showMessageDialog(gf, "Status mora biti aktivan, obradjen ili storniran!", "GRESKA", JOptionPane.ERROR_MESSAGE);
//                        return;
//                    }
                    r.setStatus(status);
                    r.setAutomehanicar(kordinator.Kordinator.getInstance().getUlogovani());
                    r.setVlasnikVozila((VlasnikVozila) gf.getjComboBoxVlasnikVozila().getSelectedItem());


                    ModelTabeleStavkeRacuna mtsr=(ModelTabeleStavkeRacuna) gf.getjTableStavke().getModel();
                    List<StavkaRacuna> stavke=mtsr.getLista();
//                    if (stavke.isEmpty()) {
//                        JOptionPane.showMessageDialog(gf, "Racun mora imati bar jednu stavku!", "GRESKA", JOptionPane.ERROR_MESSAGE);
//                        return;
//                    }
                    r.setStavke(stavke);

                    komunikacija.Komunikacija.getInstance().kreirajRacun(r);
                    JOptionPane.showMessageDialog(null, "Sistem je kreirao racun.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    
                }
                catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Sistem ne moze da kreira racun.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
     
        gf.promeniRacunAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    promeni(e);
                }catch(Exception ex){
                    Logger.getLogger(GlavnaFormaController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            private void promeni(ActionEvent e) {
                try{
                    Racun r=new Racun();
                    int id=Integer.parseInt(gf.getjTextFieldID().getText());
                    r.setIdRacun(id);
                    String datumString=gf.getjTextFieldDatum().getText();
//                    if (datumString == null || datumString.isEmpty()) {
//                        JOptionPane.showMessageDialog(gf, "Datum smene mora biti unet!");
//                        return;
//                    }
                    LocalDate datum=null;
                    try {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                        datum = LocalDate.parse(datumString, formatter);
                    } catch (Exception ex) {
                    //    JOptionPane.showMessageDialog(gf, 
                    //        "Datum mora biti u formatu dd.MM.yyyy.");
                     JOptionPane.showMessageDialog(gf, "Sistem nije uneo sve podatke!", "GRESKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    r.setDatumIzdavanja(datum);
                    
                    String status = gf.getjTextFieldStatus().getText();
                    if (status == null || status.trim().isEmpty() || (!status.equalsIgnoreCase("aktivan")
                        && !status.equalsIgnoreCase("storniran"))) {
                         JOptionPane.showMessageDialog(gf, "Nise uneti svi podaci!", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    //    JOptionPane.showMessageDialog(gf, "Status mora biti aktivan ili storniran!", "GRESKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    r.setStatus(status);
                    r.setAutomehanicar(kordinator.Kordinator.getInstance().getUlogovani());
                    r.setVlasnikVozila((VlasnikVozila) gf.getjComboBoxVlasnikVozila().getSelectedItem());


                    ModelTabeleStavkeRacuna mtsr=(ModelTabeleStavkeRacuna) gf.getjTableStavke().getModel();
                    List<StavkaRacuna> stavke=mtsr.getLista();
//                    if (stavke.isEmpty()) {
//                        JOptionPane.showMessageDialog(gf, "Racun mora imati bar jednu stavku!", "GRESKA", JOptionPane.ERROR_MESSAGE);
//                        return;
//                    }
                    r.setStavke(stavke);

                    komunikacija.Komunikacija.getInstance().promeniRacun(r);
                    JOptionPane.showMessageDialog(null, "Sistem je zapamtio racun.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    gf.dispose();
                }
                catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Sistem ne moze da zapamti racun.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void otvoriFormu() {
        gf.getjButtonPromeniRacun().setVisible(false);
        Automehanicar ulogovani=kordinator.Kordinator.getInstance().getUlogovani();
        String imePrezime=ulogovani.getIme()+" "+ulogovani.getPrezime();
        gf.setLocationRelativeTo(null);
        gf.setVisible(true);
        gf.getjLabelUlogovani().setText(imePrezime);
        
        List<StavkaRacuna> lista=new ArrayList<>();
        ModelTabeleStavkeRacuna mtsr=new ModelTabeleStavkeRacuna(lista);
        gf.getjTableStavke().setModel(mtsr);
        
        popuniComboBoxAutomehanicar();
        popuniComboBoxVlasnikVozila();
        popuniComboBoxTipUsluge();
    }

    private void popuniComboBoxAutomehanicar() {
        List<Automehanicar> sviAutomehanicari=komunikacija.Komunikacija.getInstance().ucitajAutomehanicare();
        gf.getjComboBoxAutomehanicar().removeAllItems();
        for(Automehanicar a:sviAutomehanicari){
            gf.getjComboBoxAutomehanicar().addItem(a);
        }
    }

    private void popuniComboBoxVlasnikVozila() {
        List<VlasnikVozila> sviVlasnici=komunikacija.Komunikacija.getInstance().ucitajVlasnikeVozila();
        gf.getjComboBoxVlasnikVozila().removeAllItems();
        for(VlasnikVozila v:sviVlasnici){
            gf.getjComboBoxVlasnikVozila().addItem(v);
        }
    }

    private void popuniComboBoxTipUsluge() {
        List<TipUsluge> sviTipoviUsuge=komunikacija.Komunikacija.getInstance().ucitajTipoveUsluge();
        gf.getjComboBoxTipUsluge().removeAllItems();
        for(TipUsluge tu :sviTipoviUsuge){
            gf.getjComboBoxTipUsluge().addItem(tu);
        }
    }

    public void otvoriFormu(ModForme modForme) {
//        gf.getjTextFieldID().setVisible(false);
//        gf.getjLabelID().setVisible(false);
        Automehanicar ulogovani=kordinator.Kordinator.getInstance().getUlogovani();
        String imePrezime=ulogovani.getIme()+" "+ulogovani.getPrezime();
        gf.setLocationRelativeTo(null);
        gf.setVisible(true);
        gf.getjLabelUlogovani().setText(imePrezime);
        
        List<StavkaRacuna> lista=new ArrayList<>();
        ModelTabeleStavkeRacuna mtsr=new ModelTabeleStavkeRacuna(lista);
        gf.getjTableStavke().setModel(mtsr);
        
        popuniComboBoxAutomehanicar();
        popuniComboBoxVlasnikVozila();
        popuniComboBoxTipUsluge();
        if(modForme==ModForme.IZMENI){
//            gf.getjTextFieldID().setVisible(true);
//            gf.getjLabelID().setVisible(true);
            
            gf.getjButtonKreirajRacun().setVisible(false);
            Racun r=(Racun) kordinator.Kordinator.getInstance().vratiParam("racun_za_izmenu");
            mtsr.setLista(r.getStavke());
            gf.getjTextFieldID().setEnabled(false);
            gf.getjTextFieldID().setText(r.getIdRacun()+"");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
            String datumString=r.getDatumIzdavanja().format(formatter);
            gf.getjTextFieldDatum().setText(datumString);
            
            gf.getjComboBoxAutomehanicar().setSelectedItem(r.getAutomehanicar());
            gf.getjComboBoxVlasnikVozila().setSelectedItem(r.getVlasnikVozila());
            
        }
    }
}
