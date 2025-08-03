/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;



import forme.UbaciLicniDokumentForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.LicniDokument;




public class UbaciLicniDokumentController {

     private final UbaciLicniDokumentForma ulf;
    
    public UbaciLicniDokumentController(UbaciLicniDokumentForma ulf) {
        this.ulf = ulf;
        addActionListener();    
    }

    public void otvori() {
        ulf.setVisible(true);
    }

    private void addActionListener() {
        ulf.jbtn1AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
               String tipD=(String) ulf.getjComboBox1().getSelectedItem();
               String BrojD=ulf.getjTextField4().getText();
               int brd=-1;
                try {
                 brd=Integer.parseInt(BrojD);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ulf, "predugacak br dokumenta", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                        
                }               
               
                LicniDokument ld=new LicniDokument(-1,tipD,brd);
               
                try {
                    komunikacija.Komunikacija.getInstance().kreirajLD(ld);
                    JOptionPane.showMessageDialog(ulf, "Sistem je zapamtio lični dokument.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    ulf.dispose();
                    //kordinator.Kordinator.getInstance().osvezi();
                } catch (Exception e1) {
                    JOptionPane.showMessageDialog(ulf, "Sistem ne moze da zapamti lični dokument.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    
                }
               
               
            }
        });
    }
    
    
    
}
