/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;

import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Klijent;

/**
 *
 * @author Korisnik
 */
public class UcitajKlijenteSO extends ApstraktnaGenerickaOperacija{

    private List<Klijent> klijenti=new LinkedList<>();
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            klijenti=broker.ucitajSve(new Klijent(), null);
        } catch (Exception ex) {
            Logger.getLogger(UcitajKlijenteSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Klijent> getKlijenti() {
        return klijenti;
    }

   
    
    
    
}
