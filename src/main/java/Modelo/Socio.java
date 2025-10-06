package Modelo;

public class Socio {
    protected String IDSO;
    protected String NOSO;
    protected String APESO;
    protected int TELSO;
    protected String DISO;
    protected int CANTPRES;

    public Socio(String IDSO, String NOSO, String APESO, int TELSO, String DISO) {
        this.IDSO = IDSO;
        this.NOSO = NOSO;
        this.APESO = APESO;
        this.TELSO = TELSO;
        this.DISO = DISO;
        
    }

    public Socio() {
    }
    
    
    
    
    /**
     * @return the IDSO
     */
    public String getIDSO() {
        return IDSO;
    }

    /**
     * @param IDSO the IDSO to set
     */
    public void setIDSO(String IDSO) {
        this.IDSO = IDSO;
    }

    /**
     * @return the NOSO
     */
    public String getNOSO() {
        return NOSO;
    }

    /**
     * @param NOSO the NOSO to set
     */
    public void setNOSO(String NOSO) {
        this.NOSO = NOSO;
    }

    /**
     * @return the APESO
     */
    public String getAPESO() {
        return APESO;
    }

    /**
     * @param APESO the APESO to set
     */
    public void setAPESO(String APESO) {
        this.APESO = APESO;
    }

    /**
     * @return the TELSO
     */
    public int getTELSO() {
        return TELSO;
    }

    /**
     * @param TELSO the TELSO to set
     */
    public void setTELSO(int TELSO) {
        this.TELSO = TELSO;
    }

    /**
     * @return the DISO
     */
    public String getDISO() {
        return DISO;
    }

    /**
     * @param DISO the DISO to set
     */
    public void setDISO(String DISO) {
        this.DISO = DISO;
    }

    /**
     * @return the CANTPRES
     */
    public int getCANTPRES() {
        return CANTPRES;
    }

    /**
     * @param CANTPRES the CANTPRES to set
     */
    public void setCANTPRES(int CANTPRES) {
        this.CANTPRES = CANTPRES;
    }
}
