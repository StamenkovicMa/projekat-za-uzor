/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;



public class Dispecer implements ApstraktniDomenskiObjekat{
    
    private int idDispecera;
    private String ime;
    private String prezime;
    private String email;
    private String sifra;

    public Dispecer() {
    }

    public Dispecer(int idDispecera, String ime, String prezime, String email, String sifra) {
        this.idDispecera = idDispecera;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.sifra = sifra;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    

    public int getIdDispecera() {
        return idDispecera;
    }

    public void setIdDispecera(int idDispecera) {
        this.idDispecera = idDispecera;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final Dispecer other = (Dispecer) obj;
        return this.idDispecera == other.idDispecera;
    }

    @Override
    public String toString() {
        return  ime + " " + prezime;
    }

    @Override
    public String vratiNazivTabele() {
        return "dispecer";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new LinkedList<>();
        while(rs.next()){
            int idDispecera1=rs.getInt("dispecer.idDispecera");
            String ime1=rs.getString("dispecer.ime");
            String prezime1=rs.getString("dispecer.prezime");
            String email1=rs.getString("dispecer.email");
            String sifra1=rs.getString("dispecer.sifra");
            Dispecer d=new Dispecer(idDispecera1, ime1, prezime1, email1,sifra1);
            lista.add(d);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime,prezime,email,sifra";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
         return "'"+ime+"','"+prezime+"','"+email+"','"+sifra+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "dispecer.idDispecera="+idDispecera;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='"+ime+"', prezime='"+prezime+"', email='"+email+"', sifra='"+sifra+"'";
    }
    
    
    
    
    
}
