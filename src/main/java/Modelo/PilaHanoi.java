package Modelo;

public class PilaHanoi {
    
    private int ContNodoHanoi = 0;
    
    private NodoHanoi Cabeza;

    public int getContNodoHanoi() {
        return ContNodoHanoi;
    }

    public NodoHanoi getCabeza() {
        return Cabeza;
    }
    
    public void Push(NodoHanoi N){
        ContNodoHanoi++;
        if(Cabeza==null){
            Cabeza= N;
        }else{
            N.setAbajo(Cabeza);
            Cabeza.setArriba(N);
            
            Cabeza = N;
        }
    }
    
    public void POP(){
        
        if(ContNodoHanoi > 0){
            ContNodoHanoi--;
            
            Cabeza = Cabeza.getAbajo();
        }
    }
    
    public String Peek(){
        return Cabeza.getDato();
    }
    
}
