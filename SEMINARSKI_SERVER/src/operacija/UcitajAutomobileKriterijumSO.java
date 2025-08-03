/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;


import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Automobil;

/**
 *
 * @author Korisnik
 */
public class UcitajAutomobileKriterijumSO extends ApstraktnaGenerickaOperacija{

    private List<Automobil> automobili=new LinkedList<>();
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            String uslov = "";
            HashMap<String, Object> kriterijumi = (HashMap<String, Object>) kljuc;

            String marka = (String) kriterijumi.get("marka");
            String model = (String) kriterijumi.get("model");
                        
            
            boolean dodajWhere = false;

            if (marka != null && !marka.isEmpty()) {
                if (!dodajWhere) {
                    uslov += " WHERE";
                    dodajWhere = true;
                } else {
                    uslov += " AND";
                }
                uslov += " marka = '" + marka+"'";
            }

            if (model != null && !model.isEmpty()) {
                if (!dodajWhere) {
                    uslov += " WHERE";
                    dodajWhere = true;
                } else {
                    uslov += " AND";
                }
                uslov += " model = '" + model+"'";
            }

            System.out.println(uslov);
            automobili = broker.ucitajSve(new Automobil(), uslov);
        } catch (Exception ex) {
            Logger.getLogger(UcitajAutomobileKriterijumSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Automobil> getAutomobili() {
        return automobili;
    }

    

   
    
    
}
