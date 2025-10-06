
package Controlador;


public class Nodo {

    private String[] Peli;
    private Nodo Siguiente;
    

    //PELICULA ALMACEN

    public Nodo(String[] Peli, Nodo Siguiente) {
        this.Peli = Peli;
        this.Siguiente = Siguiente;
    }
    
    public Nodo(String[] Peli) {
        this.Peli = Peli;
        this.Siguiente = null;
    }
    
    //get set
    public String[] getPeli() {
        return Peli;
    }

    public void setPeli(String[] Peli) {
        this.Peli = Peli;
    }

    public Nodo getSiguiente() {
        return Siguiente;
    }

    public void setSiguiente(Nodo Siguiente) {
        this.Siguiente = Siguiente;
    }
        
    


   
    
    
    
    
    
}
