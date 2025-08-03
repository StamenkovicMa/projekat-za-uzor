/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.IzabranAutomobilForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.Automobil;


public class IzabranAutomobilController {
    
    private final IzabranAutomobilForma iaf;
    
    public IzabranAutomobilController(IzabranAutomobilForma iuf) {
        this.iaf = iuf;
        addActionListener();
    }

    private void addActionListener() {
        iaf.jbtn1AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iaf.dispose();
            }
        });
    }

    public void otvori() {
        pripremiFormu();
        iaf.setVisible(true);
    }

    private void pripremiFormu() {
        Automobil izabran=kordinator.Kordinator.getInstance().getIzabranAutomobil();
       iaf.getjTextField1().setText(izabran.getIdAutomobila()+"");
       iaf.getjTextField2().setText(izabran.getMarka()+"");
       iaf.getjTextField3().setText(izabran.getModel()+"");
       iaf.getjTextField4().setText(izabran.getPredjeniKm()+"");
       
    }
    
    
    
}
