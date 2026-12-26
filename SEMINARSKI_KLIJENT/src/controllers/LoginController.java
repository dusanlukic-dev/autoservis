/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Automehanicar;
import domen.AutomehanicarSmena;
import forme.LoginForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author PC
 */
public class LoginController {
    private final LoginForma lf;

    public LoginController(LoginForma lf) {
        this.lf = lf;
        addAcitonListeners();
    }

    private void addAcitonListeners() {
        lf.loginAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prijava(e);
            }

            private void prijava(ActionEvent e) {
                String email=lf.getjTextFieldEmail().getText().trim();
                String password=String.valueOf(lf.getjPasswordField().getPassword());
                komunikacija.Komunikacija.getInstance().konekcija();
                Automehanicar ulogovani=komunikacija.Komunikacija.getInstance().login(email,password);
                
                if(ulogovani==null){
                    JOptionPane.showMessageDialog(lf, "Korisnicko ime i sifra nisu ispravni.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }else{
                    JOptionPane.showMessageDialog(lf, "Korisnicko ime i sifra su ispravni.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    kordinator.Kordinator.getInstance().setUlogovani(ulogovani);
                    kordinator.Kordinator.getInstance().otvoriGlavnuFormu();
                    lf.dispose();
                }
            }
        });
        
    }

    public void otvoriFormu() {
        lf.setLocationRelativeTo(null);
        lf.setVisible(true);
    }
    
    
}
