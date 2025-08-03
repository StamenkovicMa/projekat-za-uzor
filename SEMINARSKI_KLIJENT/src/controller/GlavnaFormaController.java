/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.GlavnaForma;
import model.Dispecer;

/**
 *
 * @author Korisnik
 */
public class GlavnaFormaController {
    
    private final GlavnaForma gf;
    private Dispecer ulogovani;
    
     public GlavnaFormaController(GlavnaForma gf) {
        this.gf = gf;        
        addActionListener();
    }

    private void addActionListener() {
        
    }

    public void otvori() {
        gf.setVisible(true);
        ulogovani=kordinator.Kordinator.getInstance().getUlogovani();
        String imePr=ulogovani.getIme()+" "+ulogovani.getPrezime();
        gf.getjLabel2().setText(imePr);
    }
    
    
}
