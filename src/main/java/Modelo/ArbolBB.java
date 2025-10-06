package Modelo;

import java.util.LinkedList;
import javax.swing.JPanel;

public class ArbolBB {
    private Nodo raiz;

    public boolean agregar(int dato) {
        if (raiz == null) {
            raiz = new Nodo(dato, null, null);
            return true;
        } else {
            return agregar(raiz, dato);
        }
    }

    private boolean agregar(Nodo nodo, int dato) {
        if (dato < nodo.getDato()) {
            if (nodo.getIzq() == null) {
                nodo.setIzq(new Nodo(dato, null, null));
                return true;
            } else {
                return agregar(nodo.getIzq(), dato);
            }
        } else if (dato > nodo.getDato()) {
            if (nodo.getDer() == null) {
                nodo.setDer(new Nodo(dato, null, null));
                return true;
            } else {
                return agregar(nodo.getDer(), dato);
            }
        } else {
            return false; // El dato ya existe
        }
    }

    public boolean eliminar(int dato) {
        if (raiz == null) {
            return false;
        } else {
            Nodo[] resultado = buscarNodoYPadre(raiz, null, dato);
            Nodo nodoAEliminar = resultado[0];
            Nodo padre = resultado[1];

            if (nodoAEliminar == null) {
                return false; // No se encontró el nodo
            }

            // Caso 1: Nodo a eliminar es una hoja
            if (nodoAEliminar.getIzq() == null && nodoAEliminar.getDer() == null) {
                if (padre == null) {
                    raiz = null; // El nodo a eliminar es la raíz y es una hoja
                } else if (padre.getIzq() == nodoAEliminar) {
                    padre.setIzq(null);
                } else {
                    padre.setDer(null);
                }
            }

            // Caso 2: Nodo a eliminar tiene un solo hijo
            else if (nodoAEliminar.getIzq() == null || nodoAEliminar.getDer() == null) {
                Nodo hijo = (nodoAEliminar.getIzq() != null) ? nodoAEliminar.getIzq() : nodoAEliminar.getDer();

                if (padre == null) {
                    raiz = hijo; // El nodo a eliminar es la raíz y tiene un solo hijo
                } else if (padre.getIzq() == nodoAEliminar) {
                    padre.setIzq(hijo);
                } else {
                    padre.setDer(hijo);
                }
            }

            // Caso 3: Nodo a eliminar tiene dos hijos
            else {
                Nodo sucesor = obtenerSucesor(nodoAEliminar);
                int datoSucesor = sucesor.getDato();
                eliminar(sucesor.getDato());
                nodoAEliminar.setDato(datoSucesor);
            }

            return true;
        }
    }

    private Nodo[] buscarNodoYPadre(Nodo nodo, Nodo padre, int dato) {
        if (nodo == null) {
            return new Nodo[]{null, null};
        }

        if (nodo.getDato() == dato) {
            return new Nodo[]{nodo, padre};
        } else if (dato < nodo.getDato()) {
            return buscarNodoYPadre(nodo.getIzq(), nodo, dato);
        } else {
            return buscarNodoYPadre(nodo.getDer(), nodo, dato);
        }
    }

    private Nodo obtenerSucesor(Nodo nodo) {
        Nodo sucesor = nodo.getDer();
        while (sucesor.getIzq() != null) {
            sucesor = sucesor.getIzq();
        }
        return sucesor;
    }

    public boolean existe(int dato) {
        return buscar(raiz, dato) != null;
    }

    private Nodo buscar(Nodo nodo, int dato) {
        if (nodo == null) {
            return null;
        }

        if (dato == nodo.getDato()) {
            return nodo;
        } else if (dato < nodo.getDato()) {
            return buscar(nodo.getIzq(), dato);
        } else {
            return buscar(nodo.getDer(), dato);
        }
    }

    public LinkedList<Integer> preOrden() {
        LinkedList<Integer> recorrido = new LinkedList<>();
        preOrden(raiz, recorrido);
        return recorrido;
    }

    private void preOrden(Nodo nodo, LinkedList<Integer> recorrido) {
        if (nodo != null) {
            recorrido.add(nodo.getDato());
            preOrden(nodo.getIzq(), recorrido);
            preOrden(nodo.getDer(), recorrido);
        }
    }

    public LinkedList<Integer> inOrden() {
        LinkedList<Integer> recorrido = new LinkedList<>();
        inOrden(raiz, recorrido);
        return recorrido;
    }

    private void inOrden(Nodo nodo, LinkedList<Integer> recorrido) {
        if (nodo != null) {
            inOrden(nodo.getIzq(), recorrido);
            recorrido.add(nodo.getDato());
            inOrden(nodo.getDer(), recorrido);
        }
    }

    public LinkedList<Integer> postOrden() {
        LinkedList<Integer> recorrido = new LinkedList<>();
        postOrden(raiz, recorrido);
        return recorrido;
    }

    private void postOrden(Nodo nodo, LinkedList<Integer> recorrido) {
        if (nodo != null) {
            postOrden(nodo.getIzq(), recorrido);
            postOrden(nodo.getDer(), recorrido);
            recorrido.add(nodo.getDato());
        }
    }

    public JPanel getDibujo() {
        return new ArbolExpresionGrafico(this);
    }

    // Método para obtener la raíz del árbol
    public Nodo getRaiz() {
        return raiz;
    }
}
