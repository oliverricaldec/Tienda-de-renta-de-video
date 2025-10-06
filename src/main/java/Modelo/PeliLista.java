
package Modelo;

public class PeliLista {
    private String IdPeli;
    private String nompeli;
    private String fechPeli;
    private String genPeli;

    //constructor

    public PeliLista(String IdPeli, String nompeli, String fechPeli, String genPeli) {
        this.IdPeli = IdPeli;
        this.nompeli = nompeli;
        this.fechPeli = fechPeli;
        this.genPeli = genPeli;
    }

    public PeliLista() {
    }
    
    
    //get set
    public String getIdPeli() {
        return IdPeli;
    }

    public void setIdPeli(String IdPeli) {
        this.IdPeli = IdPeli;
    }

    public String getNompeli() {
        return nompeli;
    }

    public void setNompeli(String nompeli) {
        this.nompeli = nompeli;
    }

    public String getFechPeli() {
        return fechPeli;
    }

    public void setFechPeli(String fechPeli) {
        this.fechPeli = fechPeli;
    }

    public String getGenPeli() {
        return genPeli;
    }

    public void setGenPeli(String genPeli) {
        this.genPeli = genPeli;
    }
}
