/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.LinkedList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.UgovorONajmu;

/**
 *
 * @author Korisnik
 */
public class ModelTabeleUgovor extends AbstractTableModel {

    List<UgovorONajmu> listaUgovora=new LinkedList<>();
    String[] kolone={"broj ugovora","datum najma","duzina najma u danima","dispecer","klijent","automobil"};
    
    public ModelTabeleUgovor(List<UgovorONajmu> lista){
        listaUgovora=lista;
    }
    
    @Override
    public int getRowCount() {
        return listaUgovora.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        UgovorONajmu ugovor=listaUgovora.get(rowIndex);
        switch (columnIndex) {
            case 0: return ugovor.getIdUgovora();
            case 1: return ugovor.getDatumNajma();
            case 2: return ugovor.getDuzinaNajma();
            case 3: return ugovor.getDispecer().getIme()+" "+ugovor.getDispecer().getPrezime();
            case 4: return ugovor.getKlijent().getIme()+" "+ugovor.getKlijent().getPrezime();
            case 5: return ugovor.getAutomobil().getMarka()+" "+ugovor.getAutomobil().getModel();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<UgovorONajmu> getListaUgovora() {
        return listaUgovora;
    }

    public void setListaUgovora(List<UgovorONajmu> listaUgovora) {
        this.listaUgovora = listaUgovora;
    }
    
    
    
    
}
