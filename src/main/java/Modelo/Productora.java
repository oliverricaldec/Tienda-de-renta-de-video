package Modelo;

public class Productora {
    private String IDPRODU;
    private String NOMPRODU;
    private String CORPRODU;
    private int TELFPRODU;

    public Productora(String IDPRODU, String NOMPRODU, String CORPRODU, int TELFPRODU) {
        this.IDPRODU = IDPRODU;
        this.NOMPRODU = NOMPRODU;
        this.CORPRODU = CORPRODU;
        this.TELFPRODU = TELFPRODU;
    }

    public Productora() {
    }
    
    
    public String getIDPRODU() {
        return IDPRODU;
    }

    public void setIDPRODU(String IDPRODU) {
        this.IDPRODU = IDPRODU;
    }

    public String getNOMPRODU() {
        return NOMPRODU;
    }

    public void setNOMPRODU(String NOMPRODU) {
        this.NOMPRODU = NOMPRODU;
    }

    public String getCORPRODU() {
        return CORPRODU;
    }

    public void setCORPRODU(String CORPRODU) {
        this.CORPRODU = CORPRODU;
    }

    public int getTELFPRODU() {
        return TELFPRODU;
    }

    public void setTELFPRODU(int TELFPRODU) {
        this.TELFPRODU = TELFPRODU;
    }

    
  
    
}
