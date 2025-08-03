/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.BrisanjeUgovoraOnajmuForma;
import forme.ModelTabeleUgovor;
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
public class BrisanjeUgovoraController {
    
    private final BrisanjeUgovoraOnajmuForma buf;
    List<UgovorONajmu> ugovori=new LinkedList<>();

    public BrisanjeUgovoraController(BrisanjeUgovoraOnajmuForma puf) {
        this.buf = puf;
        addActionListener();
    }

    private void addActionListener() {
        buf.addBtn1ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Dispecer d=(Dispecer) buf.getjComboBox1().getSelectedItem();
                Klijent k=(Klijent) buf.getjComboBox2().getSelectedItem();
                Automobil a=(Automobil) buf.getjComboBox3().getSelectedItem();
                //LocalDate datum=LocalDate.parse(puf.getjTextField1().toString());
                LocalDate datum=null;
                Map<String, Object> kriterijumi = new HashMap<>();
                kriterijumi.put("dispecer", d);
                kriterijumi.put("klijent", k);
                kriterijumi.put("automobil", a);
                kriterijumi.put("datum", datum);

                ugovori=komunikacija.Komunikacija.getInstance().pretragaUgovoraKriterijum(kriterijumi);
                if(ugovori!=null && !ugovori.isEmpty()){
                    JOptionPane.showMessageDialog(buf, "Sistem je našao ugovore o najmu po zadatim kriterijumima.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                }else{
                    JOptionPane.showMessageDialog(buf, "Sistem ne može da nadje ugovore o najmu po zadatim kriterijumima.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
                ModelTabeleUgovor mtu=new ModelTabeleUgovor(ugovori);
                buf.getjTable1().setModel(mtu);
                
            }
        });
        
        buf.addBtn2ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selektovan=buf.getjTable1().getSelectedRow();
                if(selektovan==-1){
                    JOptionPane.showMessageDialog(buf, "Sistem ne može da nadje ugovor o najmu.", "GREŠKA", JOptionPane.ERROR_MESSAGE);   
                    return;
                }
                JOptionPane.showMessageDialog(buf, "Sistem je našao ugovor o najmu.", "USPEH", JOptionPane.INFORMATION_MESSAGE);   
                    
                ModelTabeleUgovor mt=(ModelTabeleUgovor) buf.getjTable1().getModel();
                UgovorONajmu uu=mt.getListaUgovora().get(selektovan);
                kordinator.Kordinator.getInstance().setIzabranUgovor(uu);
                kordinator.Kordinator.getInstance().otvoriBIUF();
            }
        });
        
        buf.addBtn3ActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buf.dispose();
            }
        });
    }

    public void otvori() {
        pripremiFormu();
        buf.setVisible(true);
    }

    private void pripremiFormu() {
        List<UgovorONajmu> ugovorii=komunikacija.Komunikacija.getInstance().ucitajUgovore();
        List<Dispecer> dispeceri=komunikacija.Komunikacija.getInstance().ucitajDispecere();
        List<Klijent> klijenti=komunikacija.Komunikacija.getInstance().ucitajKlijente();
        List<Automobil> automobili=komunikacija.Komunikacija.getInstance().ucitajAutomobile();
        buf.getjComboBox1().addItem(null);
        buf.getjComboBox2().addItem(null);
        buf.getjComboBox3().addItem(null);
        for (int i = 0; i < klijenti.size(); i++) {
            buf.getjComboBox2().addItem(klijenti.get(i));
        }
        for (int i = 0; i < automobili.size(); i++) {
            buf.getjComboBox3().addItem(automobili.get(i));
        }
        for (int i = 0; i < dispeceri.size(); i++) {
            buf.getjComboBox1().addItem(dispeceri.get(i));
        }
        ModelTabeleUgovor mtu=new ModelTabeleUgovor(ugovorii);
        buf.getjTable1().setModel(mtu);
    }

    public void osvezi() {
        List<UgovorONajmu> ugovorii=komunikacija.Komunikacija.getInstance().ucitajUgovore();
        ModelTabeleUgovor mtu=new ModelTabeleUgovor(ugovorii);
        buf.getjTable1().setModel(mtu);
    }
    
    
    
}
