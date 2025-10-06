
package Modelo;

public class Pelicula {
    protected String IDPE;
    protected String NOPE;
    protected String IDPRO;
    protected int ANPE;
    protected String gen;
    protected int PRECPE;

    /**
     * @return the IDPE
     */
    public String getIDPE() {
        return IDPE;
    }

    /**
     * @param IDPE the IDPE to set
     */
    public void setIDPE(String IDPE) {
        this.IDPE = IDPE;
    }

    /**
     * @return the NOPE
     */
    public String getNOPE() {
        return NOPE;
    }

    /**
     * @param NOPE the NOPE to set
     */
    public void setNOPE(String NOPE) {
        this.NOPE = NOPE;
    }

    /**
     * @return the IDPRO
     */
    public String getIDPRO() {
        return IDPRO;
    }

    /**
     * @param IDPRO the IDPRO to set
     */
    public void setIDPRO(String IDPRO) {
        this.IDPRO = IDPRO;
    }

    /**
     * @return the ANPE
     */
    public int getANPE() {
        return ANPE;
    }

    /**
     * @param ANPE the ANPE to set
     */
    public void setANPE(int ANPE) {
        this.ANPE = ANPE;
    }

    /**
     * @return the gen
     */
    public String getGen() {
        return gen;
    }

    /**
     * @param gen the gen to set
     */
    public void setGen(String gen) {
        this.gen = gen;
    }

    /**
     * @return the PRECPE
     */
    public int getPRECPE() {
        return PRECPE;
    }

    /**
     * @param PRECPE the PRECPE to set
     */
    public void setPRECPE(int PRECPE) {
        this.PRECPE = PRECPE;
    }
}
