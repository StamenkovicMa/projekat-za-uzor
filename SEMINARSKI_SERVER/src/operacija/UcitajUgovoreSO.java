/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;

import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.UgovorONajmu;

/**
 *
 * @author Korisnik
 */
public class UcitajUgovoreSO extends ApstraktnaGenerickaOperacija{

    private List<UgovorONajmu> ugovori=new LinkedList<>();
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            ugovori=broker.ucitajSve(new UgovorONajmu(), null);
        } catch (Exception ex) {
            Logger.getLogger(UcitajUgovoreSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<UgovorONajmu> getUgovori() {
        return ugovori;
    }
    
    
    
}
