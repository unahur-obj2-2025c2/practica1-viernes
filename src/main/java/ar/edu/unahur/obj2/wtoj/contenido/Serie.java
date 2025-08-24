package ar.edu.unahur.obj2.wtoj.contenido;

import java.util.ArrayList;
import java.util.List;

public class Serie extends Contenido {

    private List<Temporada> temporadas = new ArrayList<>();

    public Serie(String titulo, Double precioBase) {
        super(titulo, precioBase);
    }

    public List<Temporada> getTemporadas() {
        return temporadas;
    }

    public void agregarTemporada(Temporada temporada) {
        temporadas.add(temporada);
    }

    @Override
    public Double precioCalcular() {
        return temporadas.stream().mapToDouble(Temporada::precio).average().orElse(0.0);

    }

}
