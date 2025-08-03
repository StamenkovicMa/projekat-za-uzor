/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.ModelTabeleKlijent;
import forme.PretragaKlijenataForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import model.Klijent;
import model.LicniDokument;



public class PretragaKlijenataController {

    private final PretragaKlijenataForma pkf;
    List<Klijent> klijenti=new LinkedList<>();
    
    public PretragaKlijenataController(PretragaKlijenataForma pretragaKlijenataForma) {
        pkf=pretragaKlijenataForma;
        addActionListener();
    }

    public void otvori() {
        pripremiFormu();
        pkf.setVisible(true);
    }

    private void addActionListener() {
       pkf.addBtn1ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LicniDokument ld=(LicniDokument) pkf.getjComboBox1().getSelectedItem();
                Klijent k=(Klijent) pkf.getjComboBox2().getSelectedItem();
                                        
                Map<String, Object> kriterijumi = new HashMap<>();
                kriterijumi.put("licniDokument", ld);
                kriterijumi.put("klijent", k);
                               

                klijenti=komunikacija.Komunikacija.getInstance().pretragaKlijenataKriterijum(kriterijumi);
                if(klijenti!=null && klijenti.size()>0){
                    JOptionPane.showMessageDialog(pkf, "Sistem je našao klijente po zadatim kriterijumima.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                }else{
                    JOptionPane.showMessageDialog(pkf, "Sistem ne može da nadje klijente po zadatim kriterijumima.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
                ModelTabeleKlijent mtk=new ModelTabeleKlijent(klijenti);
                pkf.getjTable1().setModel(mtk);
                
            }
        });
        
        pkf.addBtn2ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selektovan=pkf.getjTable1().getSelectedRow();
                if(selektovan==-1){
                    JOptionPane.showMessageDialog(pkf, "Sistem ne može da nadje klijenta.", "GREŠKA", JOptionPane.ERROR_MESSAGE);   
                    return;
                }
                JOptionPane.showMessageDialog(pkf, "Sistem je našao klijenta.", "USPEH", JOptionPane.INFORMATION_MESSAGE);   
                    
                ModelTabeleKlijent mt=(ModelTabeleKlijent) pkf.getjTable1().getModel();
                Klijent kk=mt.getListaKlijenata().get(selektovan);
                kordinator.Kordinator.getInstance().setKlijent(kk);
                kordinator.Kordinator.getInstance().otvoriIKF();
            }
        });
        
        pkf.addBtn3ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pkf.dispose();
            }
        });
        
    }
    
    private void pripremiFormu() {
        List<Klijent> klijentii=komunikacija.Komunikacija.getInstance().ucitajKlijente();
        List<LicniDokument> licnaDokumenta=komunikacija.Komunikacija.getInstance().ucitajLicnaDokumenta();
        pkf.getjComboBox1().addItem(null);
        pkf.getjComboBox2().addItem(null);
        for (int i = 0; i < licnaDokumenta.size(); i++) {
            pkf.getjComboBox1().addItem(licnaDokumenta.get(i));
        }
        for (int i = 0; i < klijentii.size(); i++) {
            pkf.getjComboBox2().addItem(klijentii.get(i));
        }
        ModelTabeleKlijent mtk=new ModelTabeleKlijent(klijentii);
        pkf.getjTable1().setModel(mtk);
    }
    
}
