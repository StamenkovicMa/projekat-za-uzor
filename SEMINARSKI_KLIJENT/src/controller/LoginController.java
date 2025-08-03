/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;


import forme.LoginForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.Dispecer;

/**
 *
 * @author Korisnik
 */
public class LoginController {
    
    private final LoginForma lf;

    public LoginController(LoginForma lf) {
        this.lf = lf;
        addActionListener();
    }

    private void addActionListener() {
        lf.loginAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                 String username=lf.getjTextField1().getText();
                 String password=String.valueOf(lf.getjPasswordField1().getPassword());
                 
                 komunikacija.Komunikacija.getInstance().konekcija();
                 Dispecer ulogovan=komunikacija.Komunikacija.getInstance().login(username,password);
                 if(ulogovan==null){
                     JOptionPane.showMessageDialog(lf, "Korisničko ime i šifra nisu ispravni.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                 }else{
                     JOptionPane.showMessageDialog(lf, "Korisničko ime i šifra su ispravni.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                     kordinator.Kordinator.getInstance().setUlogovani(ulogovan);
                     lf.dispose();
                     kordinator.Kordinator.getInstance().otvoriGF();                    
                 }
            }
        });
    }

    public void otvori() {
        lf.setVisible(true);
    }
    
    
    
}
