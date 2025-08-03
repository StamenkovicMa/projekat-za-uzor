/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.LinkedList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Automobil;



public class ModelTabeleAutomobil extends AbstractTableModel {

    List<Automobil> Automobil=new LinkedList<>();
    String[] kolone={"redni broj automobila","marka","model","predjeni kilometri"};
    
    public ModelTabeleAutomobil(List<Automobil> lista){
        Automobil=lista;
    }
    
    @Override
    public int getRowCount() {
        return Automobil.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Automobil a=Automobil.get(rowIndex);
        
        switch (columnIndex) {
            case 0: return a.getIdAutomobila();
            case 1: return a.getMarka();
            case 2: return a.getModel();
            case 3: return a.getPredjeniKm();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Automobil> getAutomobil() {
        return Automobil;
    }

    public void setAutomobil(List<Automobil> Automobil) {
        this.Automobil = Automobil;
    }
    
    
    
    
}
