/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repozitorijum.baza.implementacija;

import java.util.LinkedList;
import java.util.List;
import model.ApstraktniDomenskiObjekat;
import repozitorijum.baza.DbRepository;
import java.sql.Statement;
import java.sql.ResultSet;
import repozitorijum.baza.DbConnectionFactory;
import java.sql.PreparedStatement;



public class DBBroker implements DbRepository<ApstraktniDomenskiObjekat> {

    @Override
    public List<ApstraktniDomenskiObjekat> ucitajSve(ApstraktniDomenskiObjekat param,String uslov) throws Exception {
        List<ApstraktniDomenskiObjekat> lista=new LinkedList<>();
        String upit="SELECT * FROM "+param.vratiNazivTabele();
        if(uslov!=null){
            //POPRAITI
            upit+=uslov;            
        }
        System.out.println(upit);
        Statement st=DbConnectionFactory.getInstance().getConnection().createStatement();
        ResultSet rs=st.executeQuery(upit);
        lista=param.vratiListu(rs);
        rs.close();
        st.close();
        return lista;
    }

    //@Override
    /*public void dodaj(ApstraktniDomenskiObjekat param) throws Exception {
        String upit="INSERT INTO "+param.vratiNazivTabele()+" ("+param.vratiKoloneZaUbacivanje()+") VALUES ("+param.vratiVrednostiZaUbacivanje()+")";
        System.out.println(upit);
        Statement st=DbConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.close();
    }*/

    @Override
    public int dodaj(ApstraktniDomenskiObjekat param) throws Exception {
        String upit = "INSERT INTO " + param.vratiNazivTabele()
                + " (" + param.vratiKoloneZaUbacivanje() + ") VALUES ("
                + param.vratiVrednostiZaUbacivanje() + ")";

        System.out.println(upit);

        int primarniKljuc = -1;

        try ( PreparedStatement pst = DbConnectionFactory.getInstance()
                .getConnection().prepareStatement(upit, Statement.RETURN_GENERATED_KEYS)) {

            pst.executeUpdate();

            try ( ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) {
                    primarniKljuc = rs.getInt(1);
                }
            }
        }

        return primarniKljuc;
    }

    @Override
    public void izmeni(ApstraktniDomenskiObjekat param) throws Exception {
        String upit="UPDATE "+param.vratiNazivTabele()+" SET "+param.vratiVrednostiZaIzmenu();
        System.out.println(upit);
        Statement st=DbConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.close();
    }

    @Override
    public void obrisi(ApstraktniDomenskiObjekat param) throws Exception {
        String upit="DELETE FROM "+param.vratiNazivTabele()+" WHERE "+param.vratiPrimarniKljuc();
        System.out.println(upit);
        Statement st=DbConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.close();
    }

    @Override
    public List<ApstraktniDomenskiObjekat> ucitajSve() {//URADITI
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
