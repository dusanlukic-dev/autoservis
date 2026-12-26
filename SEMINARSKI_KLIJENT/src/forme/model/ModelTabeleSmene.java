/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Smena;
import domen.TipUsluge;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author PC
 */
public class ModelTabeleSmene extends AbstractTableModel {
    private String[] kolone={"id","naziv smene","satnica"};
    private List<Smena> lista=new ArrayList<>();
    
    public ModelTabeleSmene(List<Smena> lista){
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
        Smena s=lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return s.getIdSmena();
            case 1:
                return s.getNazivSmena();
            case 2:
                return s.getSatnica();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Smena> getLista() {
        return lista;
    }

    public void pretrazi(String nazivSmene, Double satnica) {
        List<Smena> filtriranaLista=lista.stream()
            .filter(s -> (nazivSmene == null || nazivSmene.isEmpty() ||
                s.getNazivSmena().toLowerCase().contains(nazivSmene.toLowerCase())))
            .filter(s -> (satnica == null || s.getSatnica() == satnica))
            .collect(Collectors.toList());
        this.lista=filtriranaLista;
        fireTableDataChanged();
    }
}
