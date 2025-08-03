/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;


import forme.KreirajUgovorForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;
import model.Automobil;
import model.Dispecer;
import model.Klijent;
import model.UgovorONajmu;

/**
 *
 * @author Korisnik
 */
public class KreirajUgovorController {

     private final KreirajUgovorForma kuf;
    
    public KreirajUgovorController(KreirajUgovorForma kreirajUgovorForma) {
        this.kuf = kreirajUgovorForma;
        addActionListener();    
    }

    public void otvori() {
        pripremiFormu();
        kuf.setVisible(true);
    }

    private void addActionListener() {
        kuf.jbtn4AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LocalDate datum=LocalDate.now();
                try {
                     datum=LocalDate.parse(kuf.getjTextField1().getText());
                } catch (Exception exc) {
                    System.out.println(".actionPerformed()");
                }
               
               String duzinaNajma=kuf.getjTextField2().getText();
               int duzinaN=0;
               try {
                    duzinaN=Integer.parseInt(duzinaNajma);
                } catch (NumberFormatException exce) {
                    System.out.println(".actionPerformed()");
                }
               Dispecer d=(Dispecer) kuf.getjComboBox1().getSelectedItem();
               Klijent k=(Klijent) kuf.getjComboBox2().getSelectedItem();
               Automobil a=(Automobil) kuf.getjComboBox3().getSelectedItem();
               UgovorONajmu u=new UgovorONajmu(-1,datum,duzinaN,null,d,k,a);
                try {
                    komunikacija.Komunikacija.getInstance().kreirajUgovor(u);
                    JOptionPane.showMessageDialog(kuf, "Sistem je zapamtio ugovor o najmu.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    kuf.dispose();
                    //kordinator.Kordinator.getInstance().osvezi();
                } catch (Exception e1) {
                    JOptionPane.showMessageDialog(kuf, "Sistem ne moze da zapamti ugovor o najmu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    
                }
               
               
            }
        });
        
        kuf.jbtn2AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kordinator.Kordinator.getInstance().otvoriKKF();
                //pripremiFormu();
                //Klijent kl=kordinator.Kordinator.getInstance().getDodatKlijent();
                //kuf.getjComboBox2().addItem(kl);
            }
        });
        
        kuf.jbtn3AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {                
                pripremiFormu();                
            }
        });
        
        kuf.jbtn1AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {                
                JOptionPane.showMessageDialog(kuf, "Sistem je kreirao ugovor o najmu.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
    
    private void pripremiFormu() {
        kuf.getjComboBox1().removeAllItems();
        kuf.getjComboBox2().removeAllItems();
        kuf.getjComboBox3().removeAllItems();
        List<Dispecer> dispeceri=komunikacija.Komunikacija.getInstance().ucitajDispecere();
        List<Klijent> klijenti=komunikacija.Komunikacija.getInstance().ucitajKlijente();
        List<Automobil> automobili=komunikacija.Komunikacija.getInstance().ucitajAutomobile();
        kuf.getjComboBox1().addItem(null);
        kuf.getjComboBox2().addItem(null);
        kuf.getjComboBox3().addItem(null);
        for (int i = 0; i < klijenti.size(); i++) {
            kuf.getjComboBox2().addItem(klijenti.get(i));
        }
        for (int i = 0; i < automobili.size(); i++) {
            kuf.getjComboBox3().addItem(automobili.get(i));
        }
        for (int i = 0; i < dispeceri.size(); i++) {
            kuf.getjComboBox1().addItem(dispeceri.get(i));
        }
    }
    
    
    
    
}
