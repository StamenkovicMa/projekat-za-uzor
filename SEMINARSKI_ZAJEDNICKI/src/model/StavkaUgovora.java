/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.ResultSet;
import java.util.List;




public class StavkaUgovora implements ApstraktniDomenskiObjekat{
    
    private int rbStavke;
    private UgovorONajmu ugovoronajmu;
    private int cenaNajma;
    private int pocetniKm;

    public StavkaUgovora() {
    }

    public StavkaUgovora(int rbStavke, UgovorONajmu ugovoronajmu, int cenaNajma, int pocetniKm) {
        this.rbStavke = rbStavke;
        this.ugovoronajmu = ugovoronajmu;
        this.cenaNajma = cenaNajma;
        this.pocetniKm = pocetniKm;
    }

     
    public int getRbStavke() {
        return rbStavke;
    }

    public void setRbStavke(int rbStavke) {
        this.rbStavke = rbStavke;
    }

    public int getCenaNajma() {
        return cenaNajma;
    }

    public void setCenaNajma(int cenaNajma) {
        this.cenaNajma = cenaNajma;
    }

    public int getPocetniKm() {
        return pocetniKm;
    }

    public void setPocetniKm(int pocetniKm) {
        this.pocetniKm = pocetniKm;
    }

    public UgovorONajmu getUgovoronajmu() {
        return ugovoronajmu;
    }

    public void setUgovoronajmu(UgovorONajmu ugovoronajmu) {
        this.ugovoronajmu = ugovoronajmu;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final StavkaUgovora other = (StavkaUgovora) obj;
        return this.rbStavke == other.rbStavke;
    }

    @Override
    public String toString() {
        return "StavkaUgovora{ cenaNajma=" + cenaNajma + ", pocetniKm=" + pocetniKm + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "stavkaugovora";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ugovoronajmu,rbStavke,cenaNajma,pocetniKm";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
         return ugovoronajmu.getIdUgovora()+","+rbStavke+","+cenaNajma+","+pocetniKm;
    }

    @Override
    public String vratiPrimarniKljuc() {
        //ZAVRSI
        return "";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "cenaNajma="+cenaNajma+", pocetniKm="+pocetniKm;
    }
    
    
    
    
}
