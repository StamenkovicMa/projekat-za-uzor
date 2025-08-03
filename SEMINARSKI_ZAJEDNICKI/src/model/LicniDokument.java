 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;




public class LicniDokument implements ApstraktniDomenskiObjekat{
    
    private int idDokumenta;
    private String tipDokumenta;
    private int brojDokumenta;

    public LicniDokument() {
    }

    public LicniDokument(int idDokumenta, String tipDokumenta, int brojDokumenta) {
        this.idDokumenta = idDokumenta;
        this.tipDokumenta = tipDokumenta;
        this.brojDokumenta = brojDokumenta;
    }

    public int getIdDokumenta() {
        return idDokumenta;
    }

    public void setIdDokumenta(int idDokumenta) {
        this.idDokumenta = idDokumenta;
    }

    public String getTipDokumenta() {
        return tipDokumenta;
    }

    public void setTipDokumenta(String tipDokumenta) {
        this.tipDokumenta = tipDokumenta;
    }

    public int getBrojDokumenta() {
        return brojDokumenta;
    }

    public void setBrojDokumenta(int brojDokumenta) {
        this.brojDokumenta = brojDokumenta;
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
        final LicniDokument other = (LicniDokument) obj;
        return this.idDokumenta == other.idDokumenta;
    }

    @Override
    public String toString() {
        return brojDokumenta +"";
    }

    @Override
    public String vratiNazivTabele() {
        return "licnidokument";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new LinkedList<>();
        while(rs.next()){
            int idDokumenta1=rs.getInt("licnidokument.idDokumenta");
            String tipDokumenta1=rs.getString("licnidokument.tipDokumenta");
            int brojDokumenta1=rs.getInt("licnidokument.brojDokumenta");
              LicniDokument ld=new LicniDokument(idDokumenta1, tipDokumenta1, brojDokumenta1);
            lista.add(ld);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "tipDokumenta,brojDokumenta";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
         return "'"+tipDokumenta+"',"+brojDokumenta;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "licnidokument.idDokumenta="+idDokumenta;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "tipDokumenta='"+tipDokumenta+"', broj="+brojDokumenta;
    }
    
    
    
    
}
