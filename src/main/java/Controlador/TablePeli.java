
package Controlador;

import Modelo.PeliLista;
import java.util.List;
import javax.swing.table.AbstractTableModel;


public class TablePeli extends AbstractTableModel{
    private List<Object> Peli;
    private final String[] columnNames ={"ID PELICULA", "NOMBRE","FECHA INGRESO","GENERO"};

    public TablePeli(List<Object> Peli) {
        this.Peli = Peli;
    }
    
    @Override
    public int getRowCount() {
        return Peli.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

  /*  @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Object objeto = Peli.get(rowIndex);
        if (objeto instanceof frmPedidosPeliculas) {
            frmPedidosPeliculas pelicula = (frmPedidosPeliculas) objeto;
            switch (columnIndex) {
                case 0: return pelicula.TraerIDPeli();
                case 1: return pelicula.TraerNombrePeli();
                case 2: return pelicula.TraerFechaPeli();
                case 3: return pelicula.TraerGeneroPeli();
            }
        } 
        return null;
    }*/
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Object objeto = Peli.get(rowIndex);
        if (objeto instanceof PeliLista) {
            PeliLista pelicula = (PeliLista) objeto;
            switch (columnIndex) {
                case 0: return pelicula.getIdPeli();
                case 1: return pelicula.getNompeli();
                case 2: return pelicula.getFechPeli();
                case 3: return pelicula.getGenPeli();
            }
        } 
        return null;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }



    public void removeFirst() {
        if (!Peli.isEmpty()) {
            Peli.remove(0);
            fireTableDataChanged();
        }
    }

    public void removeLast() {
        if (!Peli.isEmpty()) {
            Peli.remove(Peli.size() - 1);
            fireTableDataChanged();
        }
    }
    
}
