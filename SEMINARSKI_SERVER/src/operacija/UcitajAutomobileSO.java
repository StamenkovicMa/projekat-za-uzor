/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;

import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Automobil;


/**
 *
 * @author Korisnik
 */
public class UcitajAutomobileSO extends ApstraktnaGenerickaOperacija{

    private List<Automobil> automobili=new LinkedList<>();
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            automobili=broker.ucitajSve(new Automobil(), null);
        } catch (Exception ex) {
            Logger.getLogger(UcitajAutomobileSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Automobil> getAutomobili() {
        return automobili;
    }

    

   
    
    
    
}
