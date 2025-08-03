/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Automobil;
import model.Dispecer;
import model.Klijent;
import model.LicniDokument;
import model.UgovorONajmu;
import operacija.KreirajAutomobilSO;
import operacija.KreirajKlijentaSO;
import operacija.KreirajLicniDokumentSO;
import operacija.KreirajUgovorSO;
import operacija.LoginSO;
import operacija.ObrisiUgovorSO;
import operacija.UcitajAutomobileKriterijumSO;
import operacija.UcitajAutomobileSO;
import operacija.UcitajDispecereSO;
import operacija.UcitajKlijenteKriterijumSO;
import operacija.UcitajKlijenteSO;
import operacija.UcitajLicnaDokumentaSO;
import operacija.UcitajUgovoreKriterijumSO;
import operacija.UcitajUgovoreSO;



public class Controller {
    
    private static Controller instance;
    private Controller(){
        
    }
    public static Controller getInstance(){
        if(instance==null){
            instance=new Controller();
        }
        return instance;
    }

    public Dispecer ulogujSe(Dispecer d) throws Exception {
        LoginSO lo=new LoginSO();
        lo.izvrsi(d, null);
        System.out.println("controller server dispecer: "+lo.getD());
        return lo.getD();
    }

    public List<UgovorONajmu> ucitajUgovore() {
        try {
            UcitajUgovoreSO uuo=new UcitajUgovoreSO();
            uuo.izvrsi(null, null);
            System.out.println("controller server ugovori: "+uuo.getUgovori());
            return uuo.getUgovori();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public List<Klijent> ucitajKlijente() {
        try {
            UcitajKlijenteSO uuo=new UcitajKlijenteSO();
            uuo.izvrsi(null, null);
            System.out.println("controller server klijenti: "+uuo.getKlijenti());
            return uuo.getKlijenti();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public List<Automobil> ucitajAutomobile() {
        try {
            UcitajAutomobileSO uuo=new UcitajAutomobileSO();
            uuo.izvrsi(null, null);
            System.out.println("controller server automobili: "+uuo.getAutomobili());
            return uuo.getAutomobili();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public List<Dispecer> ucitajDispecere() {
        try {
            UcitajDispecereSO uuo=new UcitajDispecereSO();
            uuo.izvrsi(null, null);
            System.out.println("controller server dispeceri: "+uuo.getDispeceri());
            return uuo.getDispeceri();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;        
    }


    public List<UgovorONajmu> pretraziUgovoreKriterijum(Dispecer dispecer, Klijent klijent, Automobil automobil, LocalDate datum) {
       try {
           Map<String, Object> kriterijumi = new HashMap<>();
           kriterijumi.put("dispecer", dispecer);
           kriterijumi.put("klijent", klijent);
           kriterijumi.put("automobil", automobil);
           kriterijumi.put("datum", datum);
            UcitajUgovoreKriterijumSO uuo=new UcitajUgovoreKriterijumSO();
            uuo.izvrsi(null, kriterijumi);
            System.out.println("controller server ugovoriii: "+uuo.getUgovori());
            return uuo.getUgovori();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public boolean obrisiUgovor(UgovorONajmu uBrisanje) {
        try {
            ObrisiUgovorSO uuo=new ObrisiUgovorSO();
            uuo.izvrsi(uBrisanje, null);
            return true;
        } catch (Exception ex) {
            return false;
            
        }   
    }

    public List<LicniDokument> ucitajLicnaDokumenta() {
        try {
            UcitajLicnaDokumentaSO uld=new UcitajLicnaDokumentaSO();
            uld.izvrsi(null, null);
            System.out.println("controller server dispeceri: "+uld.getDokumenta());
            return uld.getDokumenta();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;    
    }

    
    public List<Klijent> pretraziKlijenteKriterijum(LicniDokument ld, Klijent kl) {
        try {
           Map<String, Object> kriterijumi = new HashMap<>();
           kriterijumi.put("licniDokument", ld);
           kriterijumi.put("klijent", kl);
           
            UcitajKlijenteKriterijumSO uuo=new UcitajKlijenteKriterijumSO();
            uuo.izvrsi(null, kriterijumi);
            System.out.println("controller server klijentiii: "+uuo.getKlijenti());
            return uuo.getKlijenti();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public List<Automobil> pretraziAutomobileKriterijum(String marka, String model) {
        try {
           Map<String, Object> kriterijumi = new HashMap<>();
           kriterijumi.put("marka", marka);
           kriterijumi.put("model", model);
           
            UcitajAutomobileKriterijumSO uuo=new UcitajAutomobileKriterijumSO();
            uuo.izvrsi(null, kriterijumi);
            System.out.println("controller server automobilii: "+uuo.getAutomobili());
            return uuo.getAutomobili();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public void dodajAutomobil(Automobil a) {
        try {
            KreirajAutomobilSO kao=new KreirajAutomobilSO();
            kao.izvrsi(a,null);
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    public void dodajKlijenta(Klijent k) {
        try {
            KreirajKlijentaSO kao=new KreirajKlijentaSO();
            kao.izvrsi(k,null);
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public LicniDokument dodajLicniDok(LicniDokument ldok) {
        try {
            KreirajLicniDokumentSO kao=new KreirajLicniDokumentSO();
            kao.izvrsi(ldok,null);
            int id=kao.getId();
            ldok.setIdDokumenta(id);
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ldok;
    }

    public void dodajUgovor(UgovorONajmu ug) {
         try {
             KreirajUgovorSO kuo=new KreirajUgovorSO();
            kuo.izvrsi(ug,null);
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    
    
    
    
}
