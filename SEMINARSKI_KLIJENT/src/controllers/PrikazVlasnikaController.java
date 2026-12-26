/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Mesto;
import domen.VlasnikVozila;
import forme.PrikazVlasnikaForma;
import forme.model.ModelTabeleVlasnici;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class PrikazVlasnikaController {//ovde se nalazi metoda pripremiFormu()
    private final PrikazVlasnikaForma pvf;

    public PrikazVlasnikaController(PrikazVlasnikaForma pvf) {
        this.pvf = pvf;
        addActionListener();
    }

    private void addActionListener() {
        pvf.addDugmeObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=pvf.getjTableVlasnici().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(pvf, "Sistem ne moze da nadje vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    try{
                        ModelTabeleVlasnici mtv=(ModelTabeleVlasnici) pvf.getjTableVlasnici().getModel();
                        VlasnikVozila v=(VlasnikVozila) mtv.getLista().get(red);
                        JOptionPane.showMessageDialog(pvf,"Sistem je nasao vlasnika vozila.","USPESNO",JOptionPane.INFORMATION_MESSAGE);                  

                    
                        komunikacija.Komunikacija.getInstance().obrisiVlasnikaVozila(v);
                        JOptionPane.showMessageDialog(pvf, "Sistem je obrisao vlasnika vozila.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();//osvezavanje tabele vlasnika
                    }
                    catch(Exception ex){
                        JOptionPane.showMessageDialog(pvf, "Sistem ne moze da obrise vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        pvf.addDugmeAzurirajActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=pvf.getjTableVlasnici().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(pvf, "Sistem ne moze da zapamti vlasnika vozila.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleVlasnici mtv=(ModelTabeleVlasnici) pvf.getjTableVlasnici().getModel();
                    VlasnikVozila v=(VlasnikVozila) mtv.getLista().get(red);
                    kordinator.Kordinator.getInstance().dodajParam("vlasnikvozila", v);
                    kordinator.Kordinator.getInstance().otvoriIzmeniVlasnikaFormu();
                    
                }
            }
        });
        
        pvf.addDugmePretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime=pvf.getjTextFieldIme().getText().trim();
                String prezime=pvf.getjTextFieldPrezime().getText().trim();
                String brojTelefona=pvf.getjTextFieldTelefon().getText().trim();
                Mesto mesto=(Mesto) pvf.getjComboBoxMesta().getSelectedItem();
                
                ModelTabeleVlasnici mtv=(ModelTabeleVlasnici) pvf.getjTableVlasnici().getModel();
                mtv.pretrazi(ime,prezime,brojTelefona,mesto);
                
                if (mtv.getLista().isEmpty()) {
                JOptionPane.showMessageDialog(
                    pvf,
                    "Sistem ne moze da nadje vlasnika vozila po zadatim kriterijumima.",
                    "GRESKA",
                    JOptionPane.ERROR_MESSAGE);
                }
                else{
                   JOptionPane.showMessageDialog(
                    pvf,
                    "Sistem je nasao vlasnika vozila po zadatim kriterijumima.",
                    "USPESNO",
                    JOptionPane.INFORMATION_MESSAGE);
                } 
            }
        });
        
        pvf.addDugmeResetujPretraguActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
    }
    

    public void otvoriFormu() {
        pripremiFormu();
        pvf.setLocationRelativeTo(null);
        pvf.setVisible(true);
    }

    public void pripremiFormu() {
        pvf.getjComboBoxMesta().removeAllItems();
        List<Mesto> mesta = komunikacija.Komunikacija.getInstance().ucitajMesta();
        mesta.add(0, null);
        System.out.println("MESTA: "+mesta);
        for(Mesto m:mesta){
            pvf.getjComboBoxMesta().addItem(m);
        }
        List<VlasnikVozila> vlasnici=komunikacija.Komunikacija.getInstance().ucitajVlasnikeVozila();
        ModelTabeleVlasnici mtv=new ModelTabeleVlasnici(vlasnici);
        pvf.getjTableVlasnici().setModel(mtv);
    }

    public void osveziFormu() {
        pripremiFormu();
    }
    
    
}
