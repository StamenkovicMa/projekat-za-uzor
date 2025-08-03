/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repozitorijum.baza;




public interface DbRepository<T> extends repozitorijum.Repozitorijum<T>{

    default public void uspostaviKonekcijuSaBazom() throws Exception{
       DbConnectionFactory.getInstance().getConnection();
    }
    
    default public void raskiniKonekcijuSaBazom() throws Exception{
       DbConnectionFactory.getInstance().getConnection().close();
    }
    
    default public void potvrdiTransakciju() throws Exception{
       DbConnectionFactory.getInstance().getConnection().commit();
    }
    
    default public void ponistiTransakciju() throws Exception{
       DbConnectionFactory.getInstance().getConnection().rollback();
    }
    
}
