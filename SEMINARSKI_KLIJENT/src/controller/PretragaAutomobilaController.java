/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.ModelTabeleAutomobil;
import forme.PretragaAutomobilaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import model.Automobil;



public class PretragaAutomobilaController {

    private final PretragaAutomobilaForma paf;
    List<Automobil> automobili=new LinkedList<>();
    
    public PretragaAutomobilaController(PretragaAutomobilaForma pretragaAutomobilaForma) {
        paf=pretragaAutomobilaForma;
        addActionListener();
    }

    public void otvori() {
        pripremiFormu();
        paf.setVisible(true);
    }

    private void addActionListener() {
       paf.addBtn1ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String marka=(String) paf.getjTextField1().getText();
                String model=(String) paf.getjTextField2().getText();
                                        
                Map<String, Object> kriterijumi = new HashMap<>();
                kriterijumi.put("marka", marka);
                kriterijumi.put("model", model);
                               

                automobili=komunikacija.Komunikacija.getInstance().pretragaAutomobilaKriterijum(kriterijumi);
                if(automobili!=null && automobili.size()>0){
                    JOptionPane.showMessageDialog(paf, "Sistem je našao automobile po zadatim kriterijumima.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                }else{
                    JOptionPane.showMessageDialog(paf, "Sistem ne može da nadje automobile po zadatim kriterijumima.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
                ModelTabeleAutomobil mtk=new ModelTabeleAutomobil(automobili);
                paf.getjTable1().setModel(mtk);
                
            }
        });
        
        paf.addBtn2ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selektovan=paf.getjTable1().getSelectedRow();
                if(selektovan==-1){
                    JOptionPane.showMessageDialog(paf, "Sistem ne može da nadje automobil.", "GREŠKA", JOptionPane.ERROR_MESSAGE);   
                    return;
                }
                JOptionPane.showMessageDialog(paf, "Sistem je našao automobil.", "USPEH", JOptionPane.INFORMATION_MESSAGE);   
                    
                ModelTabeleAutomobil mt=(ModelTabeleAutomobil) paf.getjTable1().getModel();
                Automobil aa=mt.getAutomobil().get(selektovan);
                kordinator.Kordinator.getInstance().setIzabranAutomobil(aa);
                kordinator.Kordinator.getInstance().otvoriIAF();
            }
        });
        
        paf.addBtn3ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paf.dispose();
            }
        });
    }
    
    private void pripremiFormu() {
        List<Automobil> automobilii=komunikacija.Komunikacija.getInstance().ucitajAutomobile();
        ModelTabeleAutomobil mta=new ModelTabeleAutomobil(automobilii);
        paf.getjTable1().setModel(mta);
    }
    
}
