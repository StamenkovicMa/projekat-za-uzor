/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;


import forme.KreirajAutomobilForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.Automobil;




public class KreirajAutomobilController {

     private final KreirajAutomobilForma kaf;
    
    public KreirajAutomobilController(KreirajAutomobilForma kreirajAutomobilForma) {
        this.kaf = kreirajAutomobilForma;
        addActionListener();    
    }

    public void otvori() {
        kaf.setVisible(true);
    }

    private void addActionListener() {
        kaf.jbtn1AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String marka=kaf.getjTextField1().getText();
               String model=kaf.getjTextField2().getText();
               String km=kaf.getjTextField3().getText();
               int predjeniKm=Integer.parseInt(km);
               
               Automobil a=new Automobil(-1,marka,model,predjeniKm);
                try {
                    komunikacija.Komunikacija.getInstance().kreirajAutomobil(a);
                    JOptionPane.showMessageDialog(kaf, "Sistem je zapamtio automobil.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    kaf.dispose();
                    //kordinator.Kordinator.getInstance().osvezi();
                } catch (Exception e1) {
                    JOptionPane.showMessageDialog(kaf, "Sistem ne moze da zapamti automobil.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    
                }
               
               
            }
        });
        
       kaf.jbtn2AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {                
                JOptionPane.showMessageDialog(kaf, "Sistem je kreirao automobil.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
    
    
    
}
