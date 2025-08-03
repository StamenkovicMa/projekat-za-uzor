/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;


import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Dispecer;



public class LoginSO extends ApstraktnaGenerickaOperacija{

    Dispecer d=null;
            
    @Override
    protected void preduslovi(Object param) throws Exception {
     
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            List<Dispecer> sviDispeceri=broker.ucitajSve((Dispecer)param, null);
            System.out.println("svi dispeceri: "+sviDispeceri);
            
            for (int i = 0; i < sviDispeceri.size(); i++) {
                if(((Dispecer)param).getEmail().equals(sviDispeceri.get(i).getEmail()) && ((Dispecer)param).getSifra().equals(sviDispeceri.get(i).getSifra())){
                    d=sviDispeceri.get(i);
                    return;
                }
            }
            d=null;
        } catch (Exception ex) {
            Logger.getLogger(LoginSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Dispecer getD() {
        return d;
    }
    
    
    
    
    
}
