package Modelo;

public class Actor {
    private String IDACT; 
    private String NOMACT;
    private String APEACT;
    private String IDPELI;

    public Actor(String IDACT, String NOMACT, String APEACT, String IDPELI) {
        this.IDACT = IDACT;
        this.NOMACT = NOMACT;
        this.APEACT = APEACT;
        this.IDPELI = IDPELI;
    }

    public Actor() {
    }

    /**
     * @return the IDACT
     */
    public String getIDACT() {
        return IDACT;
    }

    /**
     * @param IDACT the IDACT to set
     */
    public void setIDACT(String IDACT) {
        this.IDACT = IDACT;
    }

    /**
     * @return the NOMACT
     */
    public String getNOMACT() {
        return NOMACT;
    }

    /**
     * @param NOMACT the NOMACT to set
     */
    public void setNOMACT(String NOMACT) {
        this.NOMACT = NOMACT;
    }

    /**
     * @return the APEACT
     */
    public String getAPEACT() {
        return APEACT;
    }

    /**
     * @param APEACT the APEACT to set
     */
    public void setAPEACT(String APEACT) {
        this.APEACT = APEACT;
    }

    /**
     * @return the IDPELI
     */
    public String getIDPELI() {
        return IDPELI;
    }

    /**
     * @param IDPELI the IDPELI to set
     */
    public void setIDPELI(String IDPELI) {
        this.IDPELI = IDPELI;
    }

   
   
    
}
