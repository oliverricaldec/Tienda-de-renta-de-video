package Modelo;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JOptionPane;
import Modelo.*;

public class RLargo {
    Grafo grafo;
    ListaNodo listaNodosAdyacentes;
    ArrayList<Arista> aux = new ArrayList<Arista>();

    public RLargo(Grafo grafo){
        this.grafo = grafo;
        listaNodosAdyacentes = new ListaNodo();
    }

    private void llenarConAdyacentes(NodoGrafo nodo){
        if(nodo != null){
            ArrayList<Enlace> listaAux = nodo.getListaNodoAdyacente();
            if(listaAux != null){
                for(Enlace enlace : listaAux){
                    NodoGrafo aux2 = enlace.getNodo();
                    if(!aux2.isMarca()){
                        if(listaNodosAdyacentes.isContenido(aux2)){
                            int longitud = nodo.getLongitudCamino() + enlace.getArista().getPeso();
                            if(aux2.getLongitudCamino() < longitud){
                                aux2.setLongitudCamino(longitud);
                                aux2.setNodoAntecesorDisjktra(nodo);
                            }
                        } else {
                            aux2.setLongitudCamino(nodo.getLongitudCamino() + enlace.getArista().getPeso());
                            aux2.setNodoAntecesorDisjktra(nodo);
                            listaNodosAdyacentes.add(aux2);
                        }
                    }
                }
            }
        }
    }

    public void ejecutar(NodoGrafo nodoInicio){
        nodoInicio.setLongitudCamino(0);
        if(nodoInicio != null){
            listaNodosAdyacentes = new ListaNodo();
            listaNodosAdyacentes.add(nodoInicio);
            while(!listaNodosAdyacentes.isEmpty()){
                NodoGrafo mayor = listaNodosAdyacentes.buscarMayor();
                mayor.setMarca(true);
                listaNodosAdyacentes.remove(mayor);
                llenarConAdyacentes(mayor);
            }
        }
    }

    private void rutaLarga(NodoGrafo nodoFinal){
        aux.clear();
        NodoGrafo nAux = nodoFinal;
        while(nAux.getNodoAntecesorDisjktra() != null){
            aux.add(grafo.getArista(nAux, nAux.getNodoAntecesorDisjktra()));
            nAux = nAux.getNodoAntecesorDisjktra();
        }
    }

    public void marcarRutaLarga(NodoGrafo nodoFinal, Color color){
        if(nodoFinal != null){
            rutaLarga(nodoFinal);
            for(int i = 0; i < aux.size(); i++){
                if(!aux.isEmpty()){
                    aux.get(i).getLineaQuebrada().setColor(color);
                    aux.get(i).getLineaQuebrada().setGrosorLinea(4);
                }
            }
        }
    }
}
