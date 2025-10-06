package Modelo;

import java.awt.Color;
import java.util.ArrayList;

public class Grafo{
    private ArrayList<NodoGrafo> listaNodo;

    public Grafo(){
        listaNodo = new ArrayList<NodoGrafo>();
    }
    public boolean adjuntarNodo(NodoGrafo nodo){
        NodoGrafo nodoTemp = buscarNodo(nodo.getDato());
        if(nodoTemp == null){
            listaNodo.add(nodo);
            return true;
        }else{
            return false;
        }
    }
    
    public void crearEnlacesDirigido(NodoGrafo padre,NodoGrafo adyacente,Arista arista){
        if(padre != null && adyacente != null){
            padre.addNodoAdyacente(arista,adyacente);
        }
    }
    
    public void crearEnlacesNoDirigido(NodoGrafo padre,NodoGrafo adyacente,Arista arista){
        crearEnlacesDirigido(padre, adyacente, arista);
        crearEnlacesDirigido(adyacente,padre, arista);
    }
    

    
    public NodoGrafo buscarNodo(Object dato){
        NodoGrafo temp = null;        
        if(dato != null){
            for(NodoGrafo nodo:listaNodo){
                if(dato.equals(nodo.getDato())){
                    temp = nodo;              
                }
            }
        }
        return temp;
    }
    public NodoGrafo buscarNodo(int x, int y){
        NodoGrafo nodoAuxiliar = null;
        for(int i = 0; i < listaNodo.size(); i++){
            int xNodo = listaNodo.get(i).getCirculo().getX();
            int yNodo = listaNodo.get(i).getCirculo().getY();
            if(x > xNodo && x < (xNodo + listaNodo.get(i).getCirculo().getDiametro())){
                if(y > yNodo && y < (yNodo + listaNodo.get(i).getCirculo().getDiametro())){
                    nodoAuxiliar = listaNodo.get(i);
                    break;
                }
            }
        }
        return nodoAuxiliar;
    }
    
    public ArrayList<NodoGrafo> getAdyacentes(Object dato){
        ArrayList<NodoGrafo> lista = null;
        NodoGrafo principal = buscarNodo(dato);
        ArrayList<Enlace> aristas = principal.getListaNodoAdyacente();
        if(aristas != null){
            for(int i = 0; i < aristas.size();i++){
                lista.add(aristas.get(i).getNodo());
            }
        }
        return lista;
    }
    public ArrayList<NodoGrafo> getListaNodos(){
        return listaNodo;
    }
    public boolean isAdyacente(NodoGrafo n1,NodoGrafo n2){
        boolean aux = false;
        ArrayList<Enlace> listaAristas = n1.getListaNodoAdyacente();
        if(listaAristas != null){
            for(int i = 0;i < listaAristas.size();i++){
                if(listaAristas.get(i).getNodo() == n2){
                    aux = true;
                }
            }
        }
        return aux;
    }
    public boolean isAdyacente(Object datoNodoInicio,Object datoNodoDestino){
        boolean aux = false;
        NodoGrafo n1 = buscarNodo(datoNodoInicio);
        NodoGrafo n2 = buscarNodo(datoNodoDestino);
        ArrayList<Enlace> listaAristas = n1.getListaNodoAdyacente();
        if(listaAristas != null){
            for(int i = 0;i < listaAristas.size();i++){
                if(listaAristas.get(i).getNodo() == n2){
                    aux = true;
                }
            }
        }
        return aux;
    }
    public Arista getArista(Object datoNodo1,Object datoNodo2){
        return getArista(buscarNodo(datoNodo1),buscarNodo(datoNodo2));
    }
    public Arista getArista(String nombreVia){
        Arista aux = null;
        if(nombreVia != null){
            ArrayList<NodoGrafo> listaN = listaNodo;
            for(NodoGrafo nd:listaN){
                ArrayList<Enlace> lA = nd.getListaNodoAdyacente();
                for(Enlace enlace:lA){
                    if(enlace.getArista().getNombreArista().equals(nombreVia)){
                        aux = enlace.getArista();
                    }
                }
            }
        }
        return aux;
    }
    public Arista getArista(NodoGrafo n1,NodoGrafo n2){
        Arista aux = null;
        if(isAdyacente(n1, n2)){
            ArrayList<Enlace> listaAristas = n1.getListaNodoAdyacente();
            for(int i = 0;i < listaAristas.size();i++){
                if(listaAristas.get(i).getNodo() == n2){
                    aux = listaAristas.get(i).getArista();
                }
            }
        }else if(isAdyacente(n2, n1)){
            aux = getArista(n2, n1);
        }
        return aux;
    }
    public Enlace getEnlace(Object datoNodo1,Object datoNodo2){
        Enlace aux = null;
        if(isAdyacente(datoNodo1, datoNodo2)){
            NodoGrafo n1 = buscarNodo(datoNodo1);
            NodoGrafo n2 = buscarNodo(datoNodo2);
            ArrayList<Enlace> listaAristas = n1.getListaNodoAdyacente();
            for(int i = 0;i < listaAristas.size();i++){
                if(listaAristas.get(i).getNodo() == n2){
                    aux = listaAristas.get(i);
                }
            }
        }
        else if(isAdyacente(datoNodo2, datoNodo1)){
            aux = getEnlace(datoNodo2, datoNodo1);
        }
        return aux;
    }
    public void reiniciarGrafoParaDisjktra(){
        for(NodoGrafo n:listaNodo){
            n.setMarca(false);
            n.setNodoAntecesorDisjktra(null);
            n.setLongitudCamino(-1);
        }
    }

    public boolean eliminarNodo(NodoGrafo nodo){
        boolean retornado = false;
        if(nodo !=null){
            retornado = listaNodo.remove(nodo);
        }
        return retornado;
    }
    
    public void reiniciarColores() {
        if(listaNodo != null){
            for(NodoGrafo nodo: listaNodo){
                nodo.getCirculo().setColor(Color.CYAN);
            ArrayList<Enlace> la = nodo.getListaNodoAdyacente();
                if(la != null){
                    for(Enlace enlace:la){
                        if(enlace.getArista().isHabilitado()){
                            enlace.getArista().getLineaQuebrada().setColor(Color.black);
                            enlace.getArista().getLineaQuebrada().setGrosorLinea(1);
                        }
                    }
                }
            }
        }        
    }
    public ArrayList<Arista> aristasEntrante(NodoGrafo nodo){
        ArrayList<Arista> listaArista = null;
        for(NodoGrafo n:listaNodo){
            ArrayList<Enlace> enlaces = n.getListaNodoAdyacente();
            if(enlaces != null){
                listaArista = new ArrayList<Arista>();
                for(Enlace e:enlaces){
                    if(e.getNodo()==nodo){
                        listaArista.add(e.getArista());
                    }
                }
            }
        }
        return listaArista;
    }
    public ArrayList<Arista> aristasSaliente(NodoGrafo nodo){
        ArrayList<Arista> listaArista = null;
        if(nodo != null){
            if(listaNodo.contains(nodo)){                
                ArrayList<Enlace> listaEnlace = nodo.getListaNodoAdyacente();
                if(listaArista != null){
                    listaArista = new ArrayList<Arista>();
                    for(Enlace e:listaEnlace){
                        listaArista.add(e.getArista());
                    }
                }
            }
        }
        return listaArista;
    }
    
    private void eliminarAristas(NodoGrafo nodo){
        ArrayList<Arista> aristas = aristasSaliente(nodo);        
        for(Arista a:aristas){
            a = null;
        }
    }
    public void eliminarAristasSalientes(NodoGrafo nodo){
        ArrayList<Arista> aristas = aristasSaliente(nodo);        
        eliminarAristas(nodo);
    }
    public void eliminarAristasEntrante(NodoGrafo nodo){
        ArrayList<Arista> aristas = aristasEntrante(nodo)        ;
        eliminarAristas(nodo);
    }
}