/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.TipUsluge;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author PC
 */
public class ModelTabeleTipUsluge extends AbstractTableModel{
    private String[] kolone={"id","naziv usluge","cena"};
    private List<TipUsluge> lista=new ArrayList<>();
    
    public ModelTabeleTipUsluge(List<TipUsluge> lista){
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
        TipUsluge tu=lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return tu.getIdTipUsluge();
            case 1:
                return tu.getNazivUsluge();
            case 2:
                return tu.getCena();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<TipUsluge> getLista() {
        return lista;
    }

    public void pretrazi(String nazivUsluge, Double cena) {
        List<TipUsluge> filtriranaLista=lista.stream()
            .filter(tu -> (nazivUsluge == null || nazivUsluge.isEmpty() ||
                tu.getNazivUsluge().toLowerCase().contains(nazivUsluge.toLowerCase())))
            .filter(tu -> (cena == null || tu.getCena() == cena))
            .collect(Collectors.toList());
        this.lista=filtriranaLista;
        fireTableDataChanged();
    }
}
