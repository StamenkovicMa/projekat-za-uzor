/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;

import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.LicniDokument;


/**
 *
 * @author Korisnik
 */
public class UcitajLicnaDokumentaSO extends ApstraktnaGenerickaOperacija{

    private List<LicniDokument> dokumenta=new LinkedList<>();
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            dokumenta=broker.ucitajSve(new LicniDokument(), null);
        } catch (Exception ex) {
            Logger.getLogger(UcitajLicnaDokumentaSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<LicniDokument> getDokumenta() {
        return dokumenta;
    }

    
    
    

   
    
    
    
}
