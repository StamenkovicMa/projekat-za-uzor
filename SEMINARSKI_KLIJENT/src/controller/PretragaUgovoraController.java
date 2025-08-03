/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.ModelTabeleUgovor;
import forme.PretragaUgovoraOnajmuForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import model.Automobil;
import model.Dispecer;
import model.Klijent;
import model.UgovorONajmu;

/**
 *
 * @author Korisnik
 */
public class PretragaUgovoraController {
    
    private final PretragaUgovoraOnajmuForma puf;
    List<UgovorONajmu> ugovori=new LinkedList<>();
    
    public PretragaUgovoraController(PretragaUgovoraOnajmuForma puf) {
        this.puf = puf;
        addActionListener();
    }

    private void addActionListener() {
        puf.addBtn1ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Dispecer d=(Dispecer) puf.getjComboBox1().getSelectedItem();
                Klijent k=(Klijent) puf.getjComboBox2().getSelectedItem();
                Automobil a=(Automobil) puf.getjComboBox3().getSelectedItem();
                LocalDate datum=LocalDate.parse(puf.getjTextField1().getText());
                //LocalDate datum=null;
                Map<String, Object> kriterijumi = new HashMap<>();
                kriterijumi.put("dispecer", d);
                kriterijumi.put("klijent", k);
                kriterijumi.put("automobil", a);
                kriterijumi.put("datum", datum);

                ugovori=komunikacija.Komunikacija.getInstance().pretragaUgovoraKriterijum(kriterijumi);
                System.out.println("lista ugovora null"+ugovori);
                if(ugovori!=null && !ugovori.isEmpty()){
                    JOptionPane.showMessageDialog(puf, "Sistem je našao ugovore o najmu po zadatim kriterijumima.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                }else{
                    JOptionPane.showMessageDialog(puf, "Sistem ne može da nadje ugovore o najmu po zadatim kriterijumima.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
                ModelTabeleUgovor mtu=new ModelTabeleUgovor(ugovori);
                puf.getjTable1().setModel(mtu);
                
            }
        });
        
        puf.addBtn2ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selektovan=puf.getjTable1().getSelectedRow();
                if(selektovan==-1){
                    JOptionPane.showMessageDialog(puf, "Sistem ne može da nadje ugovor o najmu.", "GREŠKA", JOptionPane.ERROR_MESSAGE);   
                    return;
                }
                JOptionPane.showMessageDialog(puf, "Sistem je našao ugovor o najmu.", "USPEH", JOptionPane.INFORMATION_MESSAGE);   
                    
                ModelTabeleUgovor mt=(ModelTabeleUgovor) puf.getjTable1().getModel();
                UgovorONajmu uu=mt.getListaUgovora().get(selektovan);
                kordinator.Kordinator.getInstance().setIzabranUgovor(uu);
                kordinator.Kordinator.getInstance().otvoriIUF();
            }
        });
        
        puf.addBtn3ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                puf.dispose();
            }
        });
    }

    public void otvori() {
        pripremiFormu();
        puf.setVisible(true);
    }

    private void pripremiFormu() {
        List<UgovorONajmu> ugovorii=komunikacija.Komunikacija.getInstance().ucitajUgovore();
        List<Dispecer> dispeceri=komunikacija.Komunikacija.getInstance().ucitajDispecere();
        List<Klijent> klijenti=komunikacija.Komunikacija.getInstance().ucitajKlijente();
        List<Automobil> automobili=komunikacija.Komunikacija.getInstance().ucitajAutomobile();
        puf.getjComboBox1().addItem(null);
        puf.getjComboBox2().addItem(null);
        puf.getjComboBox3().addItem(null);
        for (int i = 0; i < klijenti.size(); i++) {
            puf.getjComboBox2().addItem(klijenti.get(i));
        }
        for (int i = 0; i < automobili.size(); i++) {
            puf.getjComboBox3().addItem(automobili.get(i));
        }
        for (int i = 0; i < dispeceri.size(); i++) {
            puf.getjComboBox1().addItem(dispeceri.get(i));
        }
        ModelTabeleUgovor mtu=new ModelTabeleUgovor(ugovorii);
        puf.getjTable1().setModel(mtu);
    }
    
    
    
}
