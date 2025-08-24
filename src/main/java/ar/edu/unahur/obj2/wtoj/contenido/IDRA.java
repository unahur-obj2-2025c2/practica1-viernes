package ar.edu.unahur.obj2.wtoj.contenido;

public class IDRA {
    private static IDRA instance = null;

    private IDRA() {
    }

    private Double canon = 0.0;

    public static IDRA getInstance() {
        if (instance == null) {
            instance = new IDRA();
        }
        return instance;
    }

    public Double getCanon() {

        return canon;
    }

    public void setCanon(Double canon) {
        this.canon = canon;
    }

}
