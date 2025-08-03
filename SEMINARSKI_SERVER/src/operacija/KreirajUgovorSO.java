/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;


import java.util.logging.Level;
import java.util.logging.Logger;
import model.UgovorONajmu;


/**
 *
 * @author Korisnik
 */
public class KreirajUgovorSO extends ApstraktnaGenerickaOperacija{

  
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof UgovorONajmu)){
            throw new Exception("Sistem ne može da kreira ugovor o najmu.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            broker.dodaj(param);
        } catch (Exception ex) {
            Logger.getLogger(KreirajUgovorSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }


    

   
    
    
    
}
