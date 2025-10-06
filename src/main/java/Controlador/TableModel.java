
package Controlador;

import Modelo.Cliente;
import Modelo.Socio;
import java.util.List;
import javax.swing.table.AbstractTableModel;


public class TableModel extends AbstractTableModel {
    private List<Object> datos;
    private final String[] columnNames = { "Nº Orden", "Nombre", "Apellido", "Teléfono", "Dirección" };

    public TableModel(List<Object> datos) {
        this.datos = datos;
    }

    @Override
    public int getRowCount() {
        return datos.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Object objeto = datos.get(rowIndex);
        if (objeto instanceof Cliente) {
            Cliente cliente = (Cliente) objeto;
            switch (columnIndex) {
                case 0: return cliente.getnOrden();
                case 1: return cliente.getNombre();
                case 2: return cliente.getApellido();
                case 3: return cliente.getTelefono();
                case 4: return cliente.getDireccion();
            }
        } else if (objeto instanceof Socio) {
            Socio socio = (Socio) objeto;
            switch (columnIndex) {
                case 0: return socio.getIDSO();
                case 1: return socio.getNOSO();
                case 2: return socio.getAPESO();
                case 3: return socio.getTELSO();
                case 4: return socio.getDISO();
            }
        }
        return null;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    public void addCliente(Cliente cliente) {
        datos.add(cliente);
        fireTableDataChanged();
    }

    public void addSocio(Socio socio) {
        datos.add(socio);
        fireTableDataChanged();
    }

    public void removeFirst() {
        if (!datos.isEmpty()) {
            datos.remove(0);
            fireTableDataChanged();
        }
    }

    public void removeLast() {
        if (!datos.isEmpty()) {
            datos.remove(datos.size() - 1);
            fireTableDataChanged();
        }
    }
}
