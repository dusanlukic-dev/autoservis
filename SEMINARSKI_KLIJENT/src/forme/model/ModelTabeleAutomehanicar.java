/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Automehanicar;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author PC
 */
public class ModelTabeleAutomehanicar extends AbstractTableModel {
    private String[] kolone={"id","ime","prezime","broj telefona","email","datum zaposlenja"};
    private List<Automehanicar> lista=new ArrayList<>();
    
    public ModelTabeleAutomehanicar(List<Automehanicar> lista){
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
        Automehanicar a=lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return a.getIdAutomehanicar();
            case 1:
                return a.getIme();
            case 2:
                return a.getPrezime();
            case 3:
                return a.getBrojTelefona();
            case 4:
                return a.getEmail();
            case 5:
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                return a.getDatumZaposlenja().format(formatter);
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Automehanicar> getLista() {
        return lista;
    }

    public void pretrazi(String ime, String prezime, String brojTelefona, String email) {
        List<Automehanicar> filtriranaLista=lista.stream()
            .filter(a -> ime == null || ime.isEmpty() ||
                    a.getIme().toLowerCase().contains(ime.toLowerCase()))
            .filter(a -> prezime == null || prezime.isEmpty() ||
                    a.getPrezime().toLowerCase().contains(prezime.toLowerCase()))
            .filter(a -> brojTelefona == null || brojTelefona.isEmpty() ||
                    a.getBrojTelefona().contains(brojTelefona))
            .filter(a -> email == null || email.isEmpty() ||
                    a.getEmail().toLowerCase().contains(email.toLowerCase()))
            
            .collect(Collectors.toList());
        this.lista=filtriranaLista;
        fireTableDataChanged();
    }
    
}
