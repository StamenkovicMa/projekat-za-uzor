/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kordinator;

import controller.BrisanjeIzabranogUgovoraController;
import controller.BrisanjeUgovoraController;
import controller.GlavnaFormaController;
import controller.IzabranAutomobilController;
import controller.IzabranKlijentController;
import controller.IzabranUgovorController;
import controller.KreirajAutomobilController;
import controller.KreirajKlijentaController;
import controller.KreirajUgovorController;
import controller.LoginController;
import controller.PretragaAutomobilaController;
import controller.PretragaKlijenataController;
import controller.PretragaUgovoraController;
import controller.UbaciLicniDokumentController;
import forme.BrisanjeIzabranogUgovoraForma;
import forme.BrisanjeUgovoraOnajmuForma;
import forme.GlavnaForma;
import forme.IzabranAutomobilForma;
import forme.IzabranKlijentForma;
import forme.IzabranUgovorForma;
import forme.KreirajAutomobilForma;
import forme.KreirajKlijentaForma;
import forme.KreirajUgovorForma;
import forme.LoginForma;
import forme.PretragaAutomobilaForma;
import forme.PretragaKlijenataForma;
import forme.PretragaUgovoraOnajmuForma;
import forme.UbaciLicniDokumentForma;
import model.Automobil;
import model.Dispecer;
import model.Klijent;
import model.UgovorONajmu;

/**
 *
 * @author Korisnik
 */
public class Kordinator {
    
    private Dispecer ulogovani;
    private UgovorONajmu izabranUgovor;
    private Klijent izabranKlijent;
    private Automobil izabranAutomobil;
    private Klijent dodatKlijent;
    LoginController loginController;
    GlavnaFormaController glavnaFormaController;
    PretragaUgovoraController pretragaUgovoraController;
    PretragaKlijenataController pretragaKlijenataController; 
    PretragaAutomobilaController pretragaAutomobilaController;
    BrisanjeUgovoraController brisanjeUgovoraController;
    IzabranUgovorController izabranUgovorController;
    BrisanjeIzabranogUgovoraController brisanjeIzabranogUgovoraController;
    IzabranKlijentController izabranKlijentController; 
    IzabranAutomobilController izabranAutomobilController;
    KreirajUgovorController kreirajUgovorController; 
    KreirajAutomobilController kreirajAutomobilController; 
    KreirajKlijentaController kreirajKlijentaController;
    UbaciLicniDokumentController ubaciLicniDokumentController;
    
    private static Kordinator instance;
    
    private Kordinator(){
        
    }
    
    public static Kordinator getInstance(){
        if(instance==null){
            instance=new Kordinator();
        }
        return instance;
    }

    public Dispecer getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Dispecer ulogovani) {
        this.ulogovani = ulogovani;
    }

    public UgovorONajmu getIzabranUgovor() {
        return izabranUgovor;
    }

    public void setIzabranUgovor(UgovorONajmu izabranUgovor) {
        this.izabranUgovor = izabranUgovor;
    }

    public Klijent getKlijent() {
        return izabranKlijent;
    }

    public void setKlijent(Klijent klijent) {
        this.izabranKlijent = klijent;
    }

    public Automobil getIzabranAutomobil() {
        return izabranAutomobil;
    }

    public void setIzabranAutomobil(Automobil izabranAutomobil) {
        this.izabranAutomobil = izabranAutomobil;
    }

    public Klijent getDodatKlijent() {
        return dodatKlijent;
    }

    public void setDodatKlijent(Klijent dodatKlijent) {
        this.dodatKlijent = dodatKlijent;
    }

    
    
    public void otvoriLoginFormu() {
        loginController=new LoginController(new LoginForma());
        loginController.otvori();
    }

    public void otvoriGF() {
        glavnaFormaController=new GlavnaFormaController(new GlavnaForma());
        glavnaFormaController.otvori();
    }
    
    public void otvoriPUF() {
        pretragaUgovoraController=new PretragaUgovoraController(new PretragaUgovoraOnajmuForma());
        pretragaUgovoraController.otvori();
    }

    public void otvoriPKF() {
        pretragaKlijenataController=new PretragaKlijenataController(new PretragaKlijenataForma());
        pretragaKlijenataController.otvori();
    }

    public void otvoriPAF() {
        pretragaAutomobilaController=new PretragaAutomobilaController(new PretragaAutomobilaForma());
        pretragaAutomobilaController.otvori();
    }

    public void otvoriBUF() {
        brisanjeUgovoraController=new BrisanjeUgovoraController(new BrisanjeUgovoraOnajmuForma());
        brisanjeUgovoraController.otvori();
    }
    
    public void otvoriIUF() {
        izabranUgovorController=new IzabranUgovorController(new IzabranUgovorForma());
        izabranUgovorController.otvori();
    }
    
    public void otvoriBIUF() {
        brisanjeIzabranogUgovoraController=new BrisanjeIzabranogUgovoraController(new BrisanjeIzabranogUgovoraForma());
        brisanjeIzabranogUgovoraController.otvori();
    }

    public void osvezi() {
        brisanjeUgovoraController.osvezi();
    }

    public void otvoriIKF() {
        izabranKlijentController=new IzabranKlijentController(new IzabranKlijentForma());
        izabranKlijentController.otvori();
    }

    public void otvoriIAF() {
        izabranAutomobilController=new IzabranAutomobilController(new IzabranAutomobilForma());
        izabranAutomobilController.otvori();
    }

    public void otvoriKUF() {
        kreirajUgovorController=new KreirajUgovorController(new KreirajUgovorForma());
        kreirajUgovorController.otvori();
    }

    public void otvoriKAF() {
        kreirajAutomobilController=new KreirajAutomobilController(new KreirajAutomobilForma());
        kreirajAutomobilController.otvori();
    }

    public void otvoriKKF() {
        kreirajKlijentaController=new KreirajKlijentaController(new KreirajKlijentaForma());
        kreirajKlijentaController.otvori();
    }

    public void otvoriULDF() {
        ubaciLicniDokumentController=new UbaciLicniDokumentController(new UbaciLicniDokumentForma());
        ubaciLicniDokumentController.otvori();
    }
    
}
