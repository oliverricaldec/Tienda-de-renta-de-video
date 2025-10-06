
package Modelo;

public class Cliente {
    private String nOrden;
    private String nombre;
    private String apellido;
    private String telefono;
    private String direccion;

    //constructor

    public Cliente(String nOrden, String nombre, String apellido, String telefono, String direccion) {
        this.nOrden = nOrden;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.direccion = direccion;
    }
    
    
    
    
    //get and set
    public String getnOrden() {
        return nOrden;
    }

    public void setnOrden(String nOrden) {
        this.nOrden = nOrden;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
 
    // Método toString para facilitar la impresión del objeto
    @Override
    public String toString() {
        return "nOrden: "+nOrden+", Nombre: " + nombre + ", Apellido: " + apellido + ", Telefono: " + telefono+", Direccion: "+direccion;
    }
    
}
