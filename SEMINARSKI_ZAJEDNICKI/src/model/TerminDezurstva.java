/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;


public class TerminDezurstva implements ApstraktniDomenskiObjekat{
    
    private int idTerminDezurstva;
    private String tipDezurstva;
    private int trajanjeDezurstva;

    public TerminDezurstva() {
    }

    public TerminDezurstva(int idTerminDezurstva, String tipDezurstva, int trajanjeDezurstva) {
        this.idTerminDezurstva = idTerminDezurstva;
        this.tipDezurstva = tipDezurstva;
        this.trajanjeDezurstva = trajanjeDezurstva;
    }

    public int getIdTerminDezurstva() {
        return idTerminDezurstva;
    }

    public void setIdTerminDezurstva(int idTerminDezurstva) {
        this.idTerminDezurstva = idTerminDezurstva;
    }

    public String getTipDezurstva() {
        return tipDezurstva;
    }

    public void setTipDezurstva(String tipDezurstva) {
        this.tipDezurstva = tipDezurstva;
    }

    public int getTrajanjeDezurstva() {
        return trajanjeDezurstva;
    }

    public void setTrajanjeDezurstva(int trajanjeDezurstva) {
        this.trajanjeDezurstva = trajanjeDezurstva;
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
        final TerminDezurstva other = (TerminDezurstva) obj;
        return this.idTerminDezurstva == other.idTerminDezurstva;
    }

    @Override
    public String toString() {
        return "TerminDezurstva{ tipDezurstva=" + tipDezurstva + ", trajanjeDezurstva=" + trajanjeDezurstva + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "termindezurstva";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new LinkedList<>();
        while(rs.next()){
            int idTerminDezurstva1=rs.getInt("termindezurstva.idTerminDezurstva");
            String tipDezurstva1=rs.getString("termindezurstva.tipDezurstva");
            int trajanjeDezurstva1=rs.getInt("termindezurstva.trajanjeDezurstva");
            TerminDezurstva ld=new TerminDezurstva(idTerminDezurstva1, tipDezurstva1, trajanjeDezurstva1);
            lista.add(ld);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "tipDezurstva,trajanjeDezurstva";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
         return "'"+tipDezurstva+"',"+trajanjeDezurstva;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "termindezurstva.idTerminDezurstva="+idTerminDezurstva;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "tipDezurstva='"+tipDezurstva+"', trajanjeDezurstva="+trajanjeDezurstva;
    }
    
    
    
}
