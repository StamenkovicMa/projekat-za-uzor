/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;




public class Klijent implements ApstraktniDomenskiObjekat{
    
    private int idKlijenta;
    private String ime;
    private String prezime;
    private String brojTelefona;
    private LicniDokument licniDokument;

    public Klijent() {
    }

    public Klijent(int idKlijenta, String ime, String prezime, String brojTelefona, LicniDokument licniDokument) {
        this.idKlijenta = idKlijenta;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.licniDokument = licniDokument;
    }

    
    public int getIdKlijenta() {
        return idKlijenta;
    }

    public void setIdKlijenta(int idKlijenta) {
        this.idKlijenta = idKlijenta;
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

    public String getBrojTelefona() {
        return brojTelefona;
    }

    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    
    public LicniDokument getLicniDokument() {
        return licniDokument;
    }

    public void setLicniDokument(LicniDokument licniDokument) {
        this.licniDokument = licniDokument;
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
        final Klijent other = (Klijent) obj;
        return this.idKlijenta == other.idKlijenta;
    }

    @Override
    public String toString() {
        return  ime + " " + prezime;
    }

    @Override
    public String vratiNazivTabele() {
        return "klijent";
    }
    
    //////////////////////////////ZAVRSI
    @Override
    /*public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new LinkedList<>();
        while(rs.next()){
            int idKlijenta1=rs.getInt("klijent.idKlijenta");
            String ime1=rs.getString("klijent.ime");
            String prezime1=rs.getString("klijent.prezime");
            String brtel=rs.getString("klijent.brojTelefona");
            
            int idDok=rs.getInt("licniDokument");
            
            
            Klijent k=new Klijent(idKlijenta1, ime1, prezime1, brtel, null);
            lista.add(k);
        }
        return lista;
    }*/
    
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
    List<ApstraktniDomenskiObjekat> lista = new LinkedList<>();
    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/iznajmljivanjevozila", "root", ""); // Povezivanje sa bazom
    PreparedStatement ps = null;

    try {
        while (rs.next()) {
            // Podaci o klijentu
            int idKlijenta1 = rs.getInt("klijent.idKlijenta");
            String ime1 = rs.getString("klijent.ime");
            String prezime1 = rs.getString("klijent.prezime");
            String brojTelefona1 = rs.getString("klijent.brojTelefona");
            int idDokumenta = rs.getInt("licniDokument");

            // Podaci o ličnom dokumentu
            String sql = "SELECT idDokumenta, tipDokumenta, brojDokumenta FROM licnidokument WHERE idDokumenta = ?";
            ps = connection.prepareStatement(sql);
            ps.setInt(1, idDokumenta);
            ResultSet rsDokument = ps.executeQuery();

            LicniDokument licniDokument1 = null;
            if (rsDokument.next()) {
                String tipDokumenta = rsDokument.getString("tipDokumenta");
                int brojDokumenta = rsDokument.getInt("brojDokumenta");
                licniDokument1 = new LicniDokument(idDokumenta, tipDokumenta, brojDokumenta);
            }

            Klijent klijent = new Klijent(idKlijenta1, ime1, prezime1, brojTelefona1, licniDokument1);
            lista.add(klijent);
        }
    } finally {
        // Zatvaranje resursa
        if (ps != null) ps.close();
        if (connection != null) connection.close();
    }
    return lista;
}

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime,prezime,brojTelefona,licniDokument";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
         return "'"+ime+"','"+prezime+"','"+brojTelefona+"',"+licniDokument.getIdDokumenta();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "klijent.idKlijenta="+idKlijenta;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='"+ime+"', prezime='"+prezime+"', brojTelefona='"+brojTelefona+"', licniDokument="+licniDokument.getIdDokumenta();
    }

   
    
    
    
    
}
