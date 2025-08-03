/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;


public class ZaposleniTermin implements ApstraktniDomenskiObjekat{
    
    private LocalDate datumDezurstva;
    private Dispecer dispecer;
    private TerminDezurstva terminDezurstva;

    public ZaposleniTermin() {
    }

    public ZaposleniTermin(LocalDate datumDezurstva, Dispecer dispecer, TerminDezurstva terminDezurstva) {
        this.datumDezurstva = datumDezurstva;
        this.dispecer = dispecer;
        this.terminDezurstva = terminDezurstva;
    }

    public LocalDate getDatumDezurstva() {
        return datumDezurstva;
    }

    public void setDatumDezurstva(LocalDate datumDezurstva) {
        this.datumDezurstva = datumDezurstva;
    }

    public Dispecer getDispecer() {
        return dispecer;
    }

    public void setDispecer(Dispecer dispecer) {
        this.dispecer = dispecer;
    }

    public TerminDezurstva getTermin() {
        return terminDezurstva;
    }

    public void setTermin(TerminDezurstva termin) {
        this.terminDezurstva = termin;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final ZaposleniTermin other = (ZaposleniTermin) obj;
        if (!Objects.equals(this.datumDezurstva, other.datumDezurstva)) {
            return false;
        }
        if (!Objects.equals(this.dispecer, other.dispecer)) {
            return false;
        }
        return Objects.equals(this.terminDezurstva, other.terminDezurstva);
    }

    @Override
    public String toString() {
        return "ZaposleniTermin{" + "datumDezurstva=" + datumDezurstva + ", dispecer=" + dispecer + ", termin=" + terminDezurstva + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "zaposlenitermin";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        //ZAVRSI
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datumDezurstva,dispecer,terminDezurstva";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
         return "'"+datumDezurstva+"',"+dispecer.getIdDispecera()+","+terminDezurstva.getIdTerminDezurstva();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "zaposlenitermin.datumDezurstva='"+datumDezurstva+"' AND zaposlenitermin.dispecer="+dispecer.getIdDispecera()+" AND zaposlenitermin.terminDezurstva="+terminDezurstva.getIdTerminDezurstva();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        //ZAVRSI
        return "";
    }
    
    
    
    
}
