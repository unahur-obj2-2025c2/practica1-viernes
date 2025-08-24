package ar.edu.unahur.obj2.wtoj.contenido;

public class Episodio {
    private final Integer numero;
    private String titulo;
    private Double costoEpisodio;

    public Episodio(Integer numero, String titulo, Double costoEpisodio) {
        this.numero = numero;
        this.titulo = titulo;
        this.costoEpisodio = costoEpisodio;
    }

    public Integer getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Double getCostoEpisodio() {
        return costoEpisodio;
    }

    public void setCostoEpisodio(Double costoEpisodio) {
        this.costoEpisodio = costoEpisodio;
    }

}
