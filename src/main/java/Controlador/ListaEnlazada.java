
package Controlador;

import javax.swing.JOptionPane;



public class ListaEnlazada {
    private Nodo Inicio;
    private Nodo Fin;
    
    public ListaEnlazada() {
        this.Inicio=null;
        this.Fin=null;
    }
    
    
    //get and set
    public Nodo getInicio() {
        return Inicio;
    }

    public void setInicio(Nodo Inicio) {
        this.Inicio = Inicio;
    }

    public Nodo getFin() {
        return Fin;
    }

    public void setFin(Nodo Fin) {
        this.Fin = Fin;
    }
    
    //METODO PARA INSERTAR UN NODO AL INICIO DE LA LISTA
    public void InsertarIni(String[] Peli){
        Inicio = new Nodo(Peli, Inicio);
        if(Fin==null){
            Fin=Inicio;
        }
    }
    
    //METODO PARA INSERTAR UN NODO AL FINAL DE LA LISTA
    public void InsertarFin(String[] Peli){
        if(Inicio==null){
            Inicio= Fin = new Nodo(Peli);
        }
        else{
            Fin.setSiguiente(new Nodo(Peli));
            Fin=Fin.getSiguiente();
        }
    }
    
    //METODO PARA INSERTAR UN NODO AL MEDIO DE LA LISTA

    public void insertarMedio(int indice, String[] Peli){
        Nodo anterior=null;
        Nodo tem=Inicio;
        Nodo nuevo=new Nodo(Peli);
        if (indice==0) {
            JOptionPane.showMessageDialog(null, "Utilice insertar inicio o insertar fin");
        }else{
        if(Inicio==null){
            Inicio=nuevo;
        }else{
            for (int i = 0; i < indice; i++) {
                anterior=tem;
                tem=tem.getSiguiente();
            }
            anterior.setSiguiente(nuevo);
            nuevo.setSiguiente(tem);    
        }
        }
    }
    
    //METODO PARA ELIMINAR UN NODO DEL INICIO DE LA LISTA
    public void eliminarIni(){
      Nodo tem= Inicio;
      String[] edato=tem.getPeli();
      if(Inicio==Fin){
          Inicio=null;
          Fin=null;
      } else {
          Inicio = tem.getSiguiente();
          System.out.println("Elemento eliminado");
      }
    }
    
    //METODO PARA ELIMINAR UN NODO DEL FINAL DE LA LISTA
    
    public void eliminarFin(){
	Nodo tem=Fin;
	String[] eli=tem.getPeli();
	if(Inicio==Fin){
	   Inicio=null;
	   Fin=null;
	}
	else{
	   Nodo temini=Inicio;
	   while(temini.getSiguiente()!=Fin){
	    temini=temini.getSiguiente();
	   }
	   Fin=temini;
	   Fin.setSiguiente(null);
	   System.out.println("El elemento eliminado fue-->"+eli);
	}
}
    
    //METODO PARA ELIMINAR UN NODO DEL MEDIO DE LA LISTA
    public void eliminarEsp(int x){
        Nodo anterior=null;
        Nodo tem=Inicio;
        if (x==0) {
            JOptionPane.showMessageDialog(null, "Utilice la opcion ELIMINAR INICIO");
        }else{
            for (int i = 0; i < x; i++) {
            anterior=tem;
            tem=tem.getSiguiente();
            System.out.println("vuelta"+i+"\n");
            }
        anterior.setSiguiente(anterior.getSiguiente().getSiguiente());
       
        tem.setSiguiente(null);
        }

       }
    //METODO PARA MOSTRAR LA LISTA ENLAZADA
    public void mostrar(){
        if(Inicio==null){
            System.out.println("Lista vacia");
        } else {
            Nodo elemento = Inicio;
            while(elemento != null){
                System.out.println(elemento.getPeli()+"");
                elemento=elemento.getSiguiente();
            }
            System.out.println("");    
        }
    }
    //METODO PARA BUSCAR UN ELEMENTO DE  LA LISTA ENLAZADA
    public void buscarX(String[] xdato){
        if(Inicio==null){
          System.out.println("Lista vacia...");  
        } else {
            Nodo elemento= Inicio;
            while(elemento !=null && elemento.getPeli()!=xdato){
                elemento= elemento.getSiguiente();
            }
            if(elemento !=null)
                System.out.println("Elemento encontrado...");
            else
                System.out.println("Elemento no encontrado...");
        }
        
    }
    
   
    
    
}
