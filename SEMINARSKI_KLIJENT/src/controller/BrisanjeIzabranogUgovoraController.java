/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.BrisanjeIzabranogUgovoraForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.UgovorONajmu;

/**
 *
 * @author Korisnik
 */
public class BrisanjeIzabranogUgovoraController {
    
    private final BrisanjeIzabranogUgovoraForma iuf;
    
    
    public BrisanjeIzabranogUgovoraController(BrisanjeIzabranogUgovoraForma iuf) {
        this.iuf = iuf;
        addActionListener();
    }

    private void addActionListener() {
        iuf.addBtn1ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               UgovorONajmu izabran=kordinator.Kordinator.getInstance().getIzabranUgovor();
               String poruka=komunikacija.Komunikacija.getInstance().obrisiUgovor(izabran);
                JOptionPane.showMessageDialog(iuf, poruka);
                kordinator.Kordinator.getInstance().osvezi();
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
