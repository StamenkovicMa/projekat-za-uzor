/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;


public class UgovorONajmu implements ApstraktniDomenskiObjekat{
    
    private int idUgovora;
    private LocalDate datumNajma;
    private int duzinaNajma; //u danima
    private List<StavkaUgovora> stavkeUgovora;
    private Dispecer dispecer;
    private Klijent klijent;
    private Automobil automobil;
    

    public UgovorONajmu() {
    }

    public UgovorONajmu(int idUgovora, LocalDate datumNajma, int duzinaNajma, List<StavkaUgovora> stavkeUgovora, 
            Dispecer dispecer, Klijent klijent, Automobil automobil) {
        this.idUgovora = idUgovora;
        this.datumNajma = datumNajma;
        this.duzinaNajma = duzinaNajma;
        this.stavkeUgovora = stavkeUgovora;
        this.dispecer = dispecer;
        this.klijent = klijent;
        this.automobil = automobil;
    }

    public Dispecer getDispecer() {
        return dispecer;
    }

    public void setDispecer(Dispecer dispecer) {
        this.dispecer = dispecer;
    }

    public Klijent getKlijent() {
        return klijent;
    }

    public void setKlijent(Klijent klijent) {
        this.klijent = klijent;
    }

    public Automobil getAutomobil() {
        return automobil;
    }

    public void setAutomobil(Automobil automobil) {
        this.automobil = automobil;
    }

   

    public int getIdUgovora() {
        return idUgovora;
    }

    public void setIdUgovora(int idUgovora) {
        this.idUgovora = idUgovora;
    }

    public LocalDate getDatumNajma() {
        return datumNajma;
    }

    public void setDatumNajma(LocalDate datumNajma) {
        this.datumNajma = datumNajma;
    }

    public int getDuzinaNajma() {
        return duzinaNajma;
    }

    public void setDuzinaNajma(int duzinaNajma) {
        this.duzinaNajma = duzinaNajma;
    }

    public List<StavkaUgovora> getStavkeUgovora() {
        return stavkeUgovora;
    }

    public void setStavkeUgovora(List<StavkaUgovora> stavkeUgovora) {
        this.stavkeUgovora = stavkeUgovora;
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
        final UgovorONajmu other = (UgovorONajmu) obj;
        return this.idUgovora == other.idUgovora;
    }

    @Override
    public String toString() {
        return "idUgovora=" + idUgovora + ", datumNajma=" + datumNajma + ", duzinaNajma=" + duzinaNajma;
    }

    

    @Override
    public String vratiNazivTabele() {
        return "ugovoronajmu";
    }

    /*@Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new LinkedList<>();
        while(rs.next()){
            int idUgovora1=rs.getInt("idUgovora");
            LocalDate datum1=rs.getDate("datumNajma").toLocalDate();
            int duzinaNajma1=rs.getInt("duzinaNajma");
            int idDispecera=rs.getInt("dispecer");
            int idKlijenta=rs.getInt("klijent");
            int idAutomobila=rs.getInt("automobil");
            
            
            UgovorONajmu u=new UgovorONajmu(idUgovora1, datum1, duzinaNajma1, null, null,null,null);
            lista.add(u);
        }
        return lista;
    }*/
    
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
    List<ApstraktniDomenskiObjekat> lista = new LinkedList<>();
    Connection connection = null; // Za povezivanje s bazom
    PreparedStatement psAutomobil = null;
    PreparedStatement psDispecer = null;
    PreparedStatement psKlijent = null;

    try {
         connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/iznajmljivanjevozila", "root", ""); 
        while (rs.next()) {
            // Podaci o ugovoru
            int idUgovora1 = rs.getInt("idUgovora");
            LocalDate datumNajma1 = rs.getDate("datumNajma").toLocalDate();
            int duzinaNajma1 = rs.getInt("duzinaNajma");
            int idDispecera = rs.getInt("dispecer");
            int idKlijenta = rs.getInt("klijent");
            int idAutomobila = rs.getInt("automobil");

            // Dohvatanje automobila
            String sqlAutomobil = "SELECT idAutomobila, marka, model, predjeniKm FROM automobil WHERE idAutomobila = ?";
            psAutomobil = connection.prepareStatement(sqlAutomobil);
            psAutomobil.setInt(1, idAutomobila);
            ResultSet rsAutomobil = psAutomobil.executeQuery();
            Automobil automobil = null;
            if (rsAutomobil.next()) {
                automobil = new Automobil(rsAutomobil.getInt("idAutomobila"),rsAutomobil.getString("marka"),rsAutomobil.getString("model"), rsAutomobil.getInt("predjeniKm"));
            }


            String sqlDispecer = "SELECT idDispecera, ime, prezime, email, sifra FROM dispecer WHERE idDispecera = ?";
            psDispecer = connection.prepareStatement(sqlDispecer);
            psDispecer.setInt(1, idDispecera);
            ResultSet rsDispecer = psDispecer.executeQuery();
            Dispecer dispecer = null;
            if (rsDispecer.next()) {
                dispecer = new Dispecer(rsDispecer.getInt("idDispecera"),rsDispecer.getString("ime"),rsDispecer.getString("prezime"),rsDispecer.getString("email"),rsDispecer.getString("sifra"));
            }

            String sqlKlijent = "SELECT idKlijenta, ime, prezime, brojTelefona FROM klijent WHERE idKlijenta = ?";
            psKlijent = connection.prepareStatement(sqlKlijent);
            psKlijent.setInt(1, idKlijenta);
            ResultSet rsKlijent = psKlijent.executeQuery();
            Klijent klijent = null;
            if (rsKlijent.next()) {
                klijent = new Klijent(
                    rsKlijent.getInt("idKlijenta"),
                    rsKlijent.getString("ime"),
                    rsKlijent.getString("prezime"),
                    rsKlijent.getString("brojTelefona"),
                    null 
                );
            }
            UgovorONajmu ugovor = new UgovorONajmu(idUgovora1,datumNajma1,duzinaNajma1,null, dispecer,klijent,automobil);
            lista.add(ugovor);
        }
    } finally {
        if (psAutomobil != null) psAutomobil.close();
        if (psDispecer != null) psDispecer.close();
        if (psKlijent != null) psKlijent.close();
        if (connection != null) connection.close();
    }
    return lista;
}

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datumNajma,duzinaNajma,dispecer,klijent,automobil";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
         return "'"+datumNajma+"',"+duzinaNajma+", "+dispecer.getIdDispecera()+", "+klijent.getIdKlijenta()+", "+automobil.getIdAutomobila();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "ugovoronajmu.idUgovora="+idUgovora;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "datumNajma='"+datumNajma+"', duzinaNajma="+duzinaNajma;
    }

    
    
    
}
