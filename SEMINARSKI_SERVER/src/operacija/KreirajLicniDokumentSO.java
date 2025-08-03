/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;



import java.util.logging.Level;
import java.util.logging.Logger;
import model.LicniDokument;



public class KreirajLicniDokumentSO extends ApstraktnaGenerickaOperacija{

  
    int id;
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof LicniDokument)){
            throw new Exception("Sistem ne može da kreira licni dokument.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            id=broker.dodaj(param);
        } catch (Exception ex) {
            Logger.getLogger(KreirajLicniDokumentSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int getId() {
        return id;
    }


    
   
    
    
    
}
