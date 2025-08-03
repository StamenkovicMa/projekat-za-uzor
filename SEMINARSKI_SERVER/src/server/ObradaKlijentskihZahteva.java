/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.Socket;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import komunikacija.Operacija;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import model.Automobil;
import model.Dispecer;
import model.Klijent;
import model.LicniDokument;
import model.UgovorONajmu;



public class ObradaKlijentskihZahteva extends Thread{
    
    private Socket s;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private boolean kraj=false;

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
        posiljalac=new Posiljalac(s);
        primalac=new Primalac(s);
    }
    
    

    @Override
    public void run() {
        while (!kraj) {            
            try {
                Zahtev zahtev=(Zahtev) primalac.primi();
                Odgovor odgovor=new Odgovor();
                try {
                     switch (zahtev.getOperacija()) {
                    case Operacija.LOGIN:
                        Dispecer d=(Dispecer) zahtev.getParametar();
                        Dispecer ulogovan=controller.Controller.getInstance().ulogujSe(d);
                        odgovor.setOdgovor(ulogovan);
                        break;
                    case Operacija.UCITAJ_UGOVORE:
                        List<UgovorONajmu> ugovori=controller.Controller.getInstance().ucitajUgovore();
                        odgovor.setOdgovor(ugovori);
                        break;    
                    case Operacija.UCITAJ_KLIJENTE:
                        List<Klijent> klijenti=controller.Controller.getInstance().ucitajKlijente();
                        odgovor.setOdgovor(klijenti);
                        break; 
                    case Operacija.UCITAJ_AUTOMOBILE:
                        List<Automobil> automobili=controller.Controller.getInstance().ucitajAutomobile();
                        odgovor.setOdgovor(automobili);
                        break; 
                    case Operacija.UCITAJ_DISPECERE:
                        List<Dispecer> dispeceri=controller.Controller.getInstance().ucitajDispecere();
                        odgovor.setOdgovor(dispeceri);
                        break; 
                    case Operacija.PRETRAZI_UGOVORE_PO_KRITERIJUMU:
                        Object parametar = zahtev.getParametar();
                        HashMap<String, Object> kriterijumi = (HashMap<String, Object>) parametar;

                        Dispecer dispecer = (Dispecer) kriterijumi.get("dispecer");
                        Klijent klijent = (Klijent) kriterijumi.get("klijent");
                        Automobil automobil = (Automobil) kriterijumi.get("automobil");
                        LocalDate datum = (LocalDate) kriterijumi.get("datum");
                        
                        System.out.println(dispecer+" "+klijent+" "+automobil+" "+datum);
                        List<UgovorONajmu> ugovori1 = controller.Controller.getInstance().pretraziUgovoreKriterijum(dispecer,klijent,automobil,datum);
                        odgovor.setOdgovor(ugovori1);
                        break;
                    case Operacija.OBRISI_UGOVOR:
                        try {
                        UgovorONajmu uBrisanje = (UgovorONajmu) zahtev.getParametar();
                        boolean t=controller.Controller.getInstance().obrisiUgovor(uBrisanje);
                        odgovor.setOdgovor(t);
                        } catch (Exception e) {
                            odgovor.setOdgovor(false);
                    }                            
                        break;     
                    case Operacija.UCITAJ_LICNADOK:
                        List<LicniDokument> dok=controller.Controller.getInstance().ucitajLicnaDokumenta();
                        odgovor.setOdgovor(dok);
                        break; 
                    case Operacija.PRETRAZI_KLIJENTE_PO_KRITERIJUMU:
                        Object parametar1 = zahtev.getParametar();
                        HashMap<String, Object> kriterijumi1 = (HashMap<String, Object>) parametar1;

                        LicniDokument ld = (LicniDokument) kriterijumi1.get("licniDokument");
                        Klijent kl=(Klijent) kriterijumi1.get("klijent");
                        
                        System.out.println(ld+" "+kl+" ");
                        List<Klijent> klijenti1 = controller.Controller.getInstance().pretraziKlijenteKriterijum(ld,kl);
                        odgovor.setOdgovor(klijenti1);
                        break;  
                    case Operacija.PRETRAZI_AUTOMOBILE_PO_KRITERIJUMU:
                        Object parametar2 = zahtev.getParametar();
                        HashMap<String, Object> kriterijumi2 = (HashMap<String, Object>) parametar2;

                        String marka = (String) kriterijumi2.get("marka");
                        String model = (String) kriterijumi2.get("model");
                        
                        System.out.println(marka+" "+model+" ");
                        List<Automobil> automobili1 = controller.Controller.getInstance().pretraziAutomobileKriterijum(marka,model);
                        odgovor.setOdgovor(automobili1);
                        break; 
                    case Operacija.KREIRAJ_AUTOMOBIL:
                        Automobil a=(Automobil) zahtev.getParametar();
                        controller.Controller.getInstance().dodajAutomobil(a);
                        odgovor.setOdgovor(null);
                        break; 
                    case Operacija.KREIRAJ_KLIJENTA:
                        Klijent k=(Klijent) zahtev.getParametar();
                        controller.Controller.getInstance().dodajKlijenta(k);
                        odgovor.setOdgovor(null);
                        break;   
                    case Operacija.KREIRAJ_LICNIDOK:
                        LicniDokument ldok=(LicniDokument) zahtev.getParametar();
                        ldok=controller.Controller.getInstance().dodajLicniDok(ldok);
                        odgovor.setOdgovor(ldok);
                        break;    
                    case Operacija.KREIRAJ_UGOVOR:
                        UgovorONajmu ug=(UgovorONajmu) zahtev.getParametar();
                        controller.Controller.getInstance().dodajUgovor(ug);
                        odgovor.setOdgovor(null);
                        break;        
                    default:
                        System.out.println("greska, ta operacija ne postoji");
                }
                } catch (NullPointerException e) {
                }               
                posiljalac.posalji(odgovor);
            } catch (Exception ex) {
                Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    
    public void zaustaviKlijenta(){
        kraj=true;
        try {
            s.close();
        } catch (IOException ex) {
            System.out.println("server.ObradaKlijentskihZahteva.zaustaviKlijenta()");
        }
        interrupt();
    }
    
    
    
}
