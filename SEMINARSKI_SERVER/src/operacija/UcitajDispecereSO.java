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
import model.Dispecer;


/**
 *
 * @author Korisnik
 */
public class UcitajDispecereSO extends ApstraktnaGenerickaOperacija{

    private List<Dispecer> dispeceri=new LinkedList<>();
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            dispeceri=broker.ucitajSve(new Dispecer(), null);
        } catch (Exception ex) {
            Logger.getLogger(UcitajDispecereSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Dispecer> getDispeceri() {
        return dispeceri;
    }

    
    

   
    
    
    
}
