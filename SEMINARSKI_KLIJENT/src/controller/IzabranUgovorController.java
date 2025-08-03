/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.IzabranUgovorForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.UgovorONajmu;

/**
 *
 * @author Korisnik
 */
public class IzabranUgovorController {
    
    private final IzabranUgovorForma iuf;
    
    public IzabranUgovorController(IzabranUgovorForma iuf) {
        this.iuf = iuf;
        addActionListener();
    }

    private void addActionListener() {
        iuf.jbtn1AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iuf.dispose();
            }
        });
    }

    public void otvori() {
        pripremiFormu();
        iuf.setVisible(true);
    }

    private void pripremiFormu() {
        UgovorONajmu izabran=kordinator.Kordinator.getInstance().getIzabranUgovor();
       iuf.getjTextField1().setText(izabran.getIdUgovora()+"");
       iuf.getjTextField2().setText(izabran.getDatumNajma()+"");
       iuf.getjTextField3().setText(izabran.getDuzinaNajma()+"");
       iuf.getjTextField4().setText(izabran.getDispecer()+"");
       iuf.getjTextField5().setText(izabran.getKlijent()+"");
       iuf.getjTextField6().setText(izabran.getAutomobil()+"");
       
    }
    
    
    
}
