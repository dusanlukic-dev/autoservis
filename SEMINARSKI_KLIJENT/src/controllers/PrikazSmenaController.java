/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Smena;
import forme.PrikazSmenaForma;
import forme.model.ModelTabeleSmene;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class PrikazSmenaController {
     private final PrikazSmenaForma psf;

    public PrikazSmenaController(PrikazSmenaForma psf) {
        this.psf = psf;
        addActionListener();
    }

    private void addActionListener() {
        psf.addDugmeObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=psf.getjTableSmene().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(psf, "Sistem ne moze da obrise smenu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleSmene mts=(ModelTabeleSmene) psf.getjTableSmene().getModel();
                    Smena s=(Smena) mts.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiSmenu(s);
                        JOptionPane.showMessageDialog(psf, "Sistem je obrisao smenu.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();//osvezavanje tabele 
                    }
                    catch(Exception ex){
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(psf, "Sistem ne moze da obrise smenu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        psf.addDugmeAzurirajActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red=psf.getjTableSmene().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(psf, "Sistem ne moze da zapamti smenu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    ModelTabeleSmene mts=(ModelTabeleSmene) psf.getjTableSmene().getModel();
                    Smena s=(Smena) mts.getLista().get(red);
                    kordinator.Kordinator.getInstance().dodajParam("smena", s);
                    kordinator.Kordinator.getInstance().otvoriIzmeniSmenuFormu();
                    
                }
            }
        });
        
        psf.addDugmePretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String naziv=psf.getjTextFieldNazivSmene().getText().trim();
                String sSatnica = psf.getjTextFieldSatnica().getText().trim();
                Double satnica = null;
                if (!sSatnica.isEmpty()) {
                    satnica = Double.parseDouble(sSatnica);
                }
                
                ModelTabeleSmene mts=(ModelTabeleSmene) psf.getjTableSmene().getModel();
                mts.pretrazi(naziv,satnica);
            }
        });
        
        psf.addDugmeResetujPretraguActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
    }
    

    public void otvoriFormu() {
        pripremiFormu();
        psf.setLocationRelativeTo(null);
        psf.setVisible(true);
    }

    public void pripremiFormu() {
        List<Smena> smene=komunikacija.Komunikacija.getInstance().ucitajSmene();
        ModelTabeleSmene mts=new ModelTabeleSmene(smene);
        psf.getjTableSmene().setModel(mts);
    }

    public void osveziFormu() {
        pripremiFormu();
    }
    
}
