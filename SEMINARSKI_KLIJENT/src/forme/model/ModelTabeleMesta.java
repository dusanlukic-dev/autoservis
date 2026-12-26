/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Mesto;
import domen.TipUsluge;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author PC
 */
public class ModelTabeleMesta extends AbstractTableModel{
    private String[] kolone={"id","naziv mesta"};
    private List<Mesto> lista=new ArrayList<>();
    
    public ModelTabeleMesta(List<Mesto> lista){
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
        Mesto m=lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return m.getIdMesto();
            case 1:
                return m.getNazivMesta();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Mesto> getLista() {
        return lista;
    }

    public void pretrazi(String nazivMesta) {
        List<Mesto> filtriranaLista=lista.stream()
            .filter(m -> (nazivMesta == null || nazivMesta.isEmpty() ||
                m.getNazivMesta().toLowerCase().contains(nazivMesta.toLowerCase())))
            .collect(Collectors.toList());
        this.lista=filtriranaLista;
        fireTableDataChanged();
    }
}
