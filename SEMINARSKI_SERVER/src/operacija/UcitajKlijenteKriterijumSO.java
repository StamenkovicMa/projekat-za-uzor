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
import model.Klijent;
import model.LicniDokument;

/**
 *
 * @author Korisnik
 */
public class UcitajKlijenteKriterijumSO extends ApstraktnaGenerickaOperacija{

    private List<Klijent> klijenti=new LinkedList<>();
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            String uslov = "";
            HashMap<String, Object> kriterijumi = (HashMap<String, Object>) kljuc;

            LicniDokument ld = (LicniDokument) kriterijumi.get("licniDokument");
            Klijent klijent = (Klijent) kriterijumi.get("klijent");
            
            
            boolean dodajWhere = false;

            if (ld != null) {
                if (!dodajWhere) {
                    uslov += " WHERE";
                    dodajWhere = true;
                } else {
                    uslov += " AND";
                }
                uslov += " licniDokument = " + ld.getIdDokumenta();
            }

            if (klijent != null) {
                if (!dodajWhere) {
                    uslov += " WHERE";
                    dodajWhere = true;
                } else {
                    uslov += " AND";
                }
                uslov += " idKlijenta = " + klijent.getIdKlijenta();
            }

            System.out.println(uslov);
            klijenti = broker.ucitajSve(new Klijent(), uslov);
        } catch (Exception ex) {
            Logger.getLogger(UcitajKlijenteKriterijumSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Klijent> getKlijenti() {
        return klijenti;
    }

   
    
    
}
