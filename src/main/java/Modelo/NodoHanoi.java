package Modelo;

public class NodoHanoi {
    
    private String Dato;
    private NodoHanoi Arriba;
    private NodoHanoi Abajo;

    public String getDato() {
        return Dato;
    }

    public void setDato(String Dato) {
        this.Dato = Dato;
    }

    public NodoHanoi getArriba() {
        return Arriba;
    }

    public void setArriba(NodoHanoi Arriba) {
        this.Arriba = Arriba;
    }

    public NodoHanoi getAbajo() {
        return Abajo;
    }

    public void setAbajo(NodoHanoi Abajo) {
        this.Abajo = Abajo;
    }
    
    
    
}
