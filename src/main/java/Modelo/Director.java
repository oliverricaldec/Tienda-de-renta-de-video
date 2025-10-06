package Modelo;

public class Director {
    private String IDDIRE;
    private String NOMDIRE;
    private String APEDIRE;
    private String IDPRODU;

    public Director(String IDDIRE, String NOMDIRE, String APEDIRE, String IDPRODU) {
        this.IDDIRE = IDDIRE;
        this.NOMDIRE = NOMDIRE;
        this.APEDIRE = APEDIRE;
        this.IDPRODU = IDPRODU;
    }

    public Director() {
    }

    
    
    
    
    /**
     * @return the IDDIRE
     */
    public String getIDDIRE() {
        return IDDIRE;
    }

    /**
     * @param IDDIRE the IDDIRE to set
     */
    public void setIDDIRE(String IDDIRE) {
        this.IDDIRE = IDDIRE;
    }

    /**
     * @return the NOMDIRE
     */
    public String getNOMDIRE() {
        return NOMDIRE;
    }

    /**
     * @param NOMDIRE the NOMDIRE to set
     */
    public void setNOMDIRE(String NOMDIRE) {
        this.NOMDIRE = NOMDIRE;
    }

    /**
     * @return the APEDIRE
     */
    public String getAPEDIRE() {
        return APEDIRE;
    }

    /**
     * @param APEDIRE the APEDIRE to set
     */
    public void setAPEDIRE(String APEDIRE) {
        this.APEDIRE = APEDIRE;
    }

    /**
     * @return the IDPRODU
     */
    public String getIDPRODU() {
        return IDPRODU;
    }

    /**
     * @param IDPRODU the IDPRODU to set
     */
    public void setIDPRODU(String IDPRODU) {
        this.IDPRODU = IDPRODU;
    }

    
   
   
   
}
