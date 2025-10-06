package Modelo;
import java.util.ArrayList;
import Modelo.*;

public class ListaNodo extends ArrayList<NodoGrafo>{

    public ListaNodo(){
        super();
    }
    public NodoGrafo buscarMenor(){
        NodoGrafo aux = new NodoGrafo();
        aux.setLongitudCamino(9999999);

        for(NodoGrafo nodo:this){
            if(nodo.getLongitudCamino() < aux.getLongitudCamino()){
                aux = nodo;                
            }
        }

        return aux;
    }
        public NodoGrafo buscarMayor(){
        NodoGrafo aux = new NodoGrafo();
        aux.setLongitudCamino(-9999999);

        for(NodoGrafo nodo : this){
            if(nodo.getLongitudCamino() > aux.getLongitudCamino()){
                aux = nodo;
            }
        }

        return aux;
    }
    public boolean isContenido(NodoGrafo nodo){
        boolean retornado = false;
        for(NodoGrafo n:this){
            if(n == nodo){
                retornado = true;
            }
        }
        return retornado;
    }
}