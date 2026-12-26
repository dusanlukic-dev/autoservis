/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.StavkaRacuna;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author PC
 */
public class ModelTabeleStavkeRacuna extends AbstractTableModel{
    private List<StavkaRacuna> lista=new ArrayList<>();
    private String kolone[]={"redni broj","kolicina","cena usluge","tip usluge"};
    
    public ModelTabeleStavkeRacuna(List<StavkaRacuna> lista){
        this.lista=lista;
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaRacuna sr=lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return sr.getRb();
            case 1:
                return sr.getKolicina();
            case 2:
                return sr.getCenaUsluge();
            case 3:
                return sr.getTipUsluge().getNazivUsluge();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<StavkaRacuna> getLista() {
        return lista;
    }

    public void dodajStavku(StavkaRacuna sr) {
        int trenutniRedniBr=lista.size()+1;
        sr.setRb(trenutniRedniBr);
        lista.add(sr);
        fireTableDataChanged();
        
    }

    public void obrisiStavku(StavkaRacuna sr) {
        lista.remove(sr);
        fireTableDataChanged();
    }

    public void setLista(List<StavkaRacuna> lista) {
        this.lista = lista;
    }
    
   
}
