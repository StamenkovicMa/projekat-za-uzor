/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Automobil;
import model.Dispecer;
import model.Klijent;
import model.UgovorONajmu;

/**
 *
 * @author Korisnik
 */
public class UcitajUgovoreKriterijumSO extends ApstraktnaGenerickaOperacija{

    private List<UgovorONajmu> ugovori=new LinkedList<>();
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, Object kljuc) {
        try {
            String uslov = "";
            HashMap<String, Object> kriterijumi = (HashMap<String, Object>) kljuc;

            Dispecer dispecer = (Dispecer) kriterijumi.get("dispecer");
            Klijent klijent = (Klijent) kriterijumi.get("klijent");
            Automobil automobil = (Automobil) kriterijumi.get("automobil");
            LocalDate datum = (LocalDate) kriterijumi.get("datum");

            boolean dodajWhere = false;

            if (dispecer != null) {
                if (!dodajWhere) {
                    uslov += " WHERE";
                    dodajWhere = true;
                } else {
                    uslov += " AND";
                }
                uslov += " dispecer = " + dispecer.getIdDispecera();
            }

            if (klijent != null) {
                if (!dodajWhere) {
                    uslov += " WHERE";
                    dodajWhere = true;
                } else {
                    uslov += " AND";
                }
                uslov += " klijent = " + klijent.getIdKlijenta();
            }

            if (automobil != null) {
                if (!dodajWhere) {
                    uslov += " WHERE";
                    dodajWhere = true;
                } else {
                    uslov += " AND";
                }
                uslov += " automobil = " + automobil.getIdAutomobila();
            }

            if (datum != null) {
                if (!dodajWhere) {
                    uslov += " WHERE";
                    dodajWhere = true;
                } else {
                    uslov += " AND";
                }
                uslov += " datumNajma > '" + java.sql.Date.valueOf(datum) + "'"; 
            }
            System.out.println(uslov);
            ugovori = broker.ucitajSve(new UgovorONajmu(), uslov);
        } catch (Exception ex) {
            Logger.getLogger(UcitajUgovoreKriterijumSO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<UgovorONajmu> getUgovori() {
        return ugovori;
    }
    
    
    
}
