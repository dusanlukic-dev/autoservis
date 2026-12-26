/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Mesto;
import domen.VlasnikVozila;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author PC
 */
public class ModelTabeleVlasnici extends AbstractTableModel {
    private String[] kolone={"id","ime","prezime","broj telefona","mesto"};
    private List<VlasnikVozila> lista=new ArrayList<>();
    
    public ModelTabeleVlasnici(List<VlasnikVozila> lista){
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
        VlasnikVozila v=lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return v.getIdVlasnik();
            case 1:
                return v.getIme();
            case 2:
                return v.getPrezime();
            case 3:
                return v.getBrojTelefona();
            case 4:
                return v.getMesto().getNazivMesta();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<VlasnikVozila> getLista() {
        return lista;
    }

    public void pretrazi(String ime, String prezime, String brojTelefona, Mesto mesto) {
        List<VlasnikVozila> filtriranaLista=lista.stream()
            .filter(v -> (ime == null || ime.isEmpty() || v.getIme().toLowerCase().contains(ime.toLowerCase())))
            .filter(v -> (prezime == null || prezime.isEmpty() || v.getPrezime().toLowerCase().contains(prezime.toLowerCase())))
            .filter(v -> (brojTelefona == null || brojTelefona.isEmpty() || v.getBrojTelefona().contains(brojTelefona)))
            .filter(v -> (mesto == null || v.getMesto().equals(mesto)))
            .collect(Collectors.toList());
        this.lista=filtriranaLista;
        fireTableDataChanged();
    }
    
    
}
