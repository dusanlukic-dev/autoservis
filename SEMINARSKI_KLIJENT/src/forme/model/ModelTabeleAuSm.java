/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Automehanicar;
import domen.AutomehanicarSmena;
import domen.Smena;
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
public class ModelTabeleAuSm extends AbstractTableModel{
    private String[] kolone={"idAS","automehanicar","smena","datum smene"};
    private List<AutomehanicarSmena> lista=new ArrayList<>();
    
    public ModelTabeleAuSm(List<AutomehanicarSmena> lista){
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
        AutomehanicarSmena as=lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return as.getIdAS();
            case 1:
                return as.getAutomehanicar().getIme()+" "+as.getAutomehanicar().getPrezime();
            case 2:
                return as.getSmena().getNazivSmena();
            case 3:
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.");
                return as.getDatumSmene().format(formatter);
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<AutomehanicarSmena> getLista() {
        return lista;
    }

    public void pretrazi(Automehanicar a, Smena s, LocalDate datumSmene) {
    List<AutomehanicarSmena> filtriranaLista = lista.stream()
        .filter(as -> a == null || as.getAutomehanicar().equals(a))
        .filter(as -> s == null || as.getSmena().equals(s))
        .filter(as -> datumSmene == null || as.getDatumSmene().equals(datumSmene))
        .collect(Collectors.toList());

        this.lista = filtriranaLista;
        fireTableDataChanged();
    }
    
}
