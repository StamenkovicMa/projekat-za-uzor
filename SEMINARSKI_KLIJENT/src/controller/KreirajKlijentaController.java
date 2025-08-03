/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;



import forme.KreirajKlijentaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.Klijent;
import model.LicniDokument;




public class KreirajKlijentaController {

     private final KreirajKlijentaForma kkf;
    
    public KreirajKlijentaController(KreirajKlijentaForma kkff) {
        this.kkf = kkff;
        addActionListener();    
    }

    public void otvori() {
        kkf.setVisible(true);
    }

    private void addActionListener() {
        kkf.jbtn1AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String ime=kkf.getjTextField1().getText();
               String prezime=kkf.getjTextField2().getText();
               String brTel=kkf.getjTextField3().getText();
               String tipD=(String) kkf.getjComboBox1().getSelectedItem();
               String BrojD=kkf.getjTextField4().getText();
               int brd=-1;
                try {
                 brd=Integer.parseInt(BrojD);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(kkf, "predugacak br dokumenta", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                        
                }
               
               
                LicniDokument ld=new LicniDokument(-1,tipD,brd);
                Klijent k=new Klijent(-1,ime,prezime,brTel,ld);
               
                try {
                    LicniDokument novi=komunikacija.Komunikacija.getInstance().kreirajLD(ld);
                    kordinator.Kordinator.getInstance().setDodatKlijent(k);
                    if(novi.getIdDokumenta()==-1){
                        JOptionPane.showMessageDialog(kkf, "nije sacuvan licni dok, -1", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                    k.setLicniDokument(novi);
                    komunikacija.Komunikacija.getInstance().kreirajKlijenta(k);
                    JOptionPane.showMessageDialog(kkf, "Sistem je zapamtio klijenta.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    kkf.dispose();
                    //kordinator.Kordinator.getInstance().osvezi();
                } catch (Exception e1) {
                    JOptionPane.showMessageDialog(kkf, "Sistem ne moze da zapamti klijenta.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    
                }
               
               
            }
        });
        
        
        kkf.jbtn2AddAL(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {                
                JOptionPane.showMessageDialog(kkf, "Sistem je kreirao klijenta.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
    
    
    
}
