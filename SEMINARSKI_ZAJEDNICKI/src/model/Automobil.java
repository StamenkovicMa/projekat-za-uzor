/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;




public class Automobil implements ApstraktniDomenskiObjekat{
    
    private int idAutomobila;
    private String marka;
    private String model;
    private int predjeniKm;

    public Automobil() {
    }

    public Automobil(int idAutomobila, String marka, String model, int predjeniKm) {
        this.idAutomobila = idAutomobila;
        this.marka = marka;
        this.model = model;
        this.predjeniKm = predjeniKm;
    }

    public int getIdAutomobila() {
        return idAutomobila;
    }

    public void setIdAutomobila(int idAutomobila) {
        this.idAutomobila = idAutomobila;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getPredjeniKm() {
        return predjeniKm;
    }

    public void setPredjeniKm(int predjeniKm) {
        this.predjeniKm = predjeniKm;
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
        final Automobil other = (Automobil) obj;
        return this.idAutomobila == other.idAutomobila;
    }

    @Override
    public String toString() {
        return  marka + " " + model ;
    }

    @Override
    public String vratiNazivTabele() {
        return "automobil";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
    
        List<ApstraktniDomenskiObjekat> lista=new LinkedList<>();
        while(rs.next()){
            int idAutomobila1=rs.getInt("idAutomobila");
            String marka1=rs.getString("marka");
            String model1=rs.getString("model");
            int predjeniKM=rs.getInt("predjeniKm");
            Automobil a=new Automobil(idAutomobila1, marka1, model1, predjeniKM);
            lista.add(a);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "marka,model,predjeniKm";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+marka+"','"+model+"',"+predjeniKm;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "automobil.idAutomobila="+idAutomobila;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "marka='"+marka+"', model='"+model+", predjeniKm="+predjeniKm;
    }
    
    
    
}
