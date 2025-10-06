package Modelo;

public class Enlace{
    private Arista arista;
    private NodoGrafo nodo;

    public Enlace(){
        this(new Arista(),new NodoGrafo());
    }
    public Enlace(Arista arista,NodoGrafo nodo){
        this.arista = arista;
        this.nodo = nodo;
    }
    public void setArista(Arista arista){
        this.arista = arista;
    }
    public Arista getArista(){
        return arista;
    }
    public void setNodo(NodoGrafo nodo){
        this.nodo = nodo;
    }
    public NodoGrafo getNodo(){
        return nodo;
    }
}
