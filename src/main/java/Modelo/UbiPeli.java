package Modelo;

public class UbiPeli {
    private String IDUBI;
    private String SECUBI;
    private String IDPELI;
    private int NCOLUBI;
    private int NFILUBI;

    public UbiPeli(String IDUBI, String SECUBI, String IDPELI, int NCOLUBI, int NFILUBI) {
        this.IDUBI = IDUBI;
        this.SECUBI = SECUBI;
        this.IDPELI = IDPELI;
        this.NCOLUBI = NCOLUBI;
        this.NFILUBI = NFILUBI;
    }

    public UbiPeli() {
    }

    
    
    public String getIDUBI() {
        return IDUBI;
    }

    public void setIDUBI(String IDUBI) {
        this.IDUBI = IDUBI;
    }

    public String getSECUBI() {
        return SECUBI;
    }

    public void setSECUBI(String SECUBI) {
        this.SECUBI = SECUBI;
    }

    public String getIDPELI() {
        return IDPELI;
    }

    public void setIDPELI(String IDPELI) {
        this.IDPELI = IDPELI;
    }

    public int getNCOLUBI() {
        return NCOLUBI;
    }

    public void setNCOLUBI(int NCOLUBI) {
        this.NCOLUBI = NCOLUBI;
    }

    public int getNFILUBI() {
        return NFILUBI;
    }

    public void setNFILUBI(int NFILUBI) {
        this.NFILUBI = NFILUBI;
    }

    
    
}
