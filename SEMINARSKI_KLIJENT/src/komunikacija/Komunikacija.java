/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.IOException;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import model.Automobil;
import model.Dispecer;
import model.Klijent;
import model.LicniDokument;
import model.UgovorONajmu;

/**
 *
 * @author Korisnik
 */
public class Komunikacija {
    
    private Socket s;
    private Primalac primalac;
    private Posiljalac posiljalac;
    
    private static Komunikacija instance;
    private Komunikacija(){
        
    }
    public static Komunikacija getInstance(){
        if(instance==null){
            instance=new Komunikacija();
        }
        return instance;
    }
    
    public void konekcija(){
        try {
            s=new Socket("localhost",9000);
            primalac=new Primalac(s);
            posiljalac=new Posiljalac(s);
        } catch (IOException ex) {
            System.out.println("GRESKA");
            //Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Dispecer login(String username,String password) {
        Dispecer d=new Dispecer(-1, null, null, username,password);
        Zahtev z=new Zahtev(Operacija.LOGIN, d);
        posiljalac.posalji(z);
        
        Odgovor odg=(Odgovor) primalac.primi();
        Dispecer ulogovan=(Dispecer) odg.getOdgovor();
        return ulogovan;
    }

    public List<UgovorONajmu> ucitajUgovore() {
        List<UgovorONajmu> ugovori=new LinkedList<>();
        Zahtev z=new Zahtev(Operacija.UCITAJ_UGOVORE, null);
        posiljalac.posalji(z);
        ///
        Odgovor odg=(Odgovor) primalac.primi();
        ugovori=(List<UgovorONajmu>) odg.getOdgovor();
        return ugovori;
    }

    public List<Klijent> ucitajKlijente() {
        List<Klijent> klijenti=new LinkedList<>();
        Zahtev z=new Zahtev(Operacija.UCITAJ_KLIJENTE, null);
        posiljalac.posalji(z);
        ///
        Odgovor odg=(Odgovor) primalac.primi();
        klijenti=(List<Klijent>) odg.getOdgovor();
        return klijenti;
    }

    public List<Automobil> ucitajAutomobile() {
        List<Automobil> automobili=new LinkedList<>();
        Zahtev z=new Zahtev(Operacija.UCITAJ_AUTOMOBILE, null);
        posiljalac.posalji(z);
        ///
        Odgovor odg=(Odgovor) primalac.primi();
        automobili=(List<Automobil>) odg.getOdgovor();
        return automobili;
    }

    public List<Dispecer> ucitajDispecere() {
        List<Dispecer> dispeceri=new LinkedList<>();
        Zahtev z=new Zahtev(Operacija.UCITAJ_DISPECERE, null);
        posiljalac.posalji(z);
        ///
        Odgovor odg=(Odgovor) primalac.primi();
        dispeceri=(List<Dispecer>) odg.getOdgovor();
        return dispeceri;
    }

    public List<UgovorONajmu> pretragaUgovoraKriterijum(Map<String, Object> kriterijumi) {
        Zahtev z=new Zahtev(Operacija.PRETRAZI_UGOVORE_PO_KRITERIJUMU,kriterijumi);
        posiljalac.posalji(z);
        
        List<UgovorONajmu> lista=new LinkedList<>();
        Odgovor odg=(Odgovor) primalac.primi();
        lista= (List<UgovorONajmu>) odg.getOdgovor();
        System.out.println("lista ugovora kriterijum "+lista);
        return lista;
    }

    public String obrisiUgovor(UgovorONajmu izabran) {
        Zahtev z=new Zahtev(Operacija.OBRISI_UGOVOR,izabran);
        posiljalac.posalji(z);
        
        Odgovor odg=(Odgovor) primalac.primi();
        boolean t=(boolean) odg.getOdgovor();
        if(t==true){
            return "Sistem je obrisao ugovor o najmu.";
        }else{
            return "Sistem ne može da obriše ugovor o najmu.";
        }
    }

    public List<LicniDokument> ucitajLicnaDokumenta() {
        List<LicniDokument> dokumenta=new LinkedList<>();
        Zahtev z=new Zahtev(Operacija.UCITAJ_LICNADOK, null);
        posiljalac.posalji(z);
        ///
        Odgovor odg=(Odgovor) primalac.primi();
        dokumenta=(List<LicniDokument>) odg.getOdgovor();
        return dokumenta;
    }

    public List<Klijent> pretragaKlijenataKriterijum(Map<String, Object> kriterijumi) {
        Zahtev z=new Zahtev(Operacija.PRETRAZI_KLIJENTE_PO_KRITERIJUMU,kriterijumi);
        posiljalac.posalji(z);
        
        List<Klijent> lista=new LinkedList<>();
        Odgovor odg=(Odgovor) primalac.primi();
        lista= (List<Klijent>) odg.getOdgovor();
        System.out.println("lista KLIJENATA kriterijum "+lista);
        return lista;
    }

    public List<Automobil> pretragaAutomobilaKriterijum(Map<String, Object> kriterijumi) {
        Zahtev z=new Zahtev(Operacija.PRETRAZI_AUTOMOBILE_PO_KRITERIJUMU,kriterijumi);
        posiljalac.posalji(z);
        
        List<Automobil> lista=new LinkedList<>();
        Odgovor odg=(Odgovor) primalac.primi();
        lista= (List<Automobil>) odg.getOdgovor();
        System.out.println("lista automobila kriterijum "+lista);
        return lista;
    }

    public void kreirajAutomobil(Automobil a) {
        Zahtev z=new Zahtev(Operacija.KREIRAJ_AUTOMOBIL,a);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
        if(odg.getOdgovor()==null){
            System.out.println("uspeh, dodat automobil");
        }else{
             System.out.println("neuspeh, nije dodat automobil");
        }
    }

    public void kreirajKlijenta(Klijent k) {
        Zahtev z=new Zahtev(Operacija.KREIRAJ_KLIJENTA,k);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
        if(odg.getOdgovor()==null){
            System.out.println("uspeh, dodat klijent");
        }else{
             System.out.println("neuspeh, nije dodat klijent");
        }
    }

    public LicniDokument kreirajLD(LicniDokument ld) {
        Zahtev z=new Zahtev(Operacija.KREIRAJ_LICNIDOK,ld);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
        if(odg.getOdgovor()!=null){
            System.out.println("uspeh, dodat licni dok");
        }else{
             System.out.println("neuspeh, nije dodat licni dok");
        }
        return (LicniDokument) odg.getOdgovor();
    }

    public void kreirajUgovor(UgovorONajmu u) {
        Zahtev z=new Zahtev(Operacija.KREIRAJ_UGOVOR,u);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
        if(odg.getOdgovor()!=null){
            System.out.println("uspeh, dodat ugovor");
        }else{
             System.out.println("neuspeh, nije dodat ugovor");
        }
        
    }
    
    
}
