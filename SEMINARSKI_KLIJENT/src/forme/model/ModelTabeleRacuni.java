/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Automehanicar;
import domen.Racun;
import domen.Smena;
import domen.VlasnikVozila;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author PC
 */
public class ModelTabeleRacuni extends AbstractTableModel {
    List<Racun> lista=new ArrayList<>();
    String kolone[]={"id","datum izdavanja","status","automehanicar","vlasnik vozila","iznos"};
    
    public ModelTabeleRacuni(List<Racun> lista){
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
        Racun r=lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return r.getIdRacun();
            case 1:
                return r.getDatumIzdavanja();
            case 2:
                return r.getStatus();
            case 3:
                return r.getAutomehanicar().getIme()+" "+r.getAutomehanicar().getPrezime();
            case 4:
                return r.getVlasnikVozila().getIme()+" "+r.getVlasnikVozila().getPrezime();
            case 5:
                return r.getUkupanIznos();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Racun> getLista() {
        return lista;
    }
    
   
    public void pretrazi(String status, Automehanicar a, VlasnikVozila v, LocalDate datum) {
        List<Racun> filtriranaLista = lista.stream()
        .filter(r -> (status == null || status.isEmpty() || 
                r.getStatus().toString().toLowerCase().contains(status.toLowerCase())))
        .filter(r -> (a == null || r.getAutomehanicar().equals(a)))
        .filter(r -> (v == null || r.getVlasnikVozila().equals(v)))
        .filter(r -> (datum == null || r.getDatumIzdavanja().equals(datum)))
        .collect(Collectors.toList());
        lista = filtriranaLista;
        fireTableDataChanged();
    }
    
    
}
