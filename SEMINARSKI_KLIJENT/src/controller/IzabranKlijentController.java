/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.IzabranKlijentForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.Klijent;


public class IzabranKlijentController {
    
    private final IzabranKlijentForma ikf;
    
    public IzabranKlijentController(IzabranKlijentForma iuf) {
        this.ikf = iuf;
        addActionListener();
    }

    private void addActionListener() {
        ikf.jbtn1AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ikf.dispose();
            }
        });
    }

    public void otvori() {
        pripremiFormu();
        ikf.setVisible(true);
    }

    private void pripremiFormu() {
        Klijent izabran=kordinator.Kordinator.getInstance().getKlijent();
       ikf.getjTextField1().setText(izabran.getIdKlijenta()+"");
       ikf.getjTextField2().setText(izabran.getIme()+"");
       ikf.getjTextField3().setText(izabran.getPrezime()+"");
       ikf.getjTextField4().setText(izabran.getBrojTelefona()+"");
       ikf.getjTextField5().setText(izabran.getLicniDokument().getTipDokumenta()+": "+izabran.getLicniDokument().getBrojDokumenta());
      
    }
    
    
    
}
