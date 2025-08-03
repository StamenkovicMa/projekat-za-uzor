/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija;

import repozitorijum.Repozitorijum;
import repozitorijum.baza.DbRepository;
import repozitorijum.baza.implementacija.DBBroker;

/**
 *
 * @author Korisnik
 */
public abstract class ApstraktnaGenerickaOperacija {
    
    protected final Repozitorijum broker;

    public ApstraktnaGenerickaOperacija() {
        this.broker = new DBBroker();
    }
    
    public final void izvrsi(Object objekat,Object kljuc)throws Exception{
        try {
            preduslovi(objekat);
            zapocniTransakciju();
            izvrsiOperaciju(objekat,kljuc);
            potvrdiTransakciju();
        } catch (Exception e) {
            ponistiTransakciju();
            throw e;
        } finally {
           // ugasiKonekciju();
        }
        
    }

    protected abstract void preduslovi(Object param)throws Exception;

    private void zapocniTransakciju() throws Exception {
        ((DbRepository)broker).uspostaviKonekcijuSaBazom();
    }

    protected abstract void izvrsiOperaciju(Object param, Object kljuc);

    private void potvrdiTransakciju() throws Exception {
        ((DbRepository)broker).potvrdiTransakciju();
    }

    private void ponistiTransakciju() throws Exception {
        ((DbRepository)broker).ponistiTransakciju();
    }

    private void ugasiKonekciju() throws Exception {
        ((DbRepository)broker).raskiniKonekcijuSaBazom();
    }
    
    
}
