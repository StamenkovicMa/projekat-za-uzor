/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.LinkedList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Klijent;


public class ModelTabeleKlijent extends AbstractTableModel {

    List<Klijent> listaKlijenata=new LinkedList<>();
    String[] kolone={"ime","prezime","broj telefona","licni dokument"};
    
    public ModelTabeleKlijent(List<Klijent> lista){
        listaKlijenata=lista;
    }
    
    @Override
    public int getRowCount() {
        return listaKlijenata.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Klijent k=listaKlijenata.get(rowIndex);
        
        switch (columnIndex) {
            case 0: return k.getIme();
            case 1: return k.getPrezime();
            case 2: return k.getBrojTelefona();
            case 3: if(k.getLicniDokument()==null)return null; return k.getLicniDokument().getTipDokumenta()+": "+k.getLicniDokument().getBrojDokumenta();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Klijent> getListaKlijenata() {
        return listaKlijenata;
    }

    public void setListaKlijenata(List<Klijent> listaKlijenata) {
        this.listaKlijenata = listaKlijenata;
    }
    
    
    
    
}
