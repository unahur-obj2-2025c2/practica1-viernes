package ar.edu.unahur.obj2.wtoj;

import ar.edu.unahur.obj2.wtoj.contenido.Documental;
import ar.edu.unahur.obj2.wtoj.contenido.Contenido;
import ar.edu.unahur.obj2.wtoj.contenido.Episodio;
import ar.edu.unahur.obj2.wtoj.contenido.IDRA;
import ar.edu.unahur.obj2.wtoj.contenido.Serie;
import ar.edu.unahur.obj2.wtoj.contenido.Temporada;

public class Main {
    public static void main(String[] args) {

        Documental documental = new Documental("El Diego", 33.00);

        Temporada t1 = new Temporada(1);
        t1.agregarEpisodio(new Episodio(1, "T1-Ep1", 10.0));
        t1.agregarEpisodio(new Episodio(2, "T1-Ep2", 20.0));

        Temporada t2 = new Temporada(2);
        t2.agregarEpisodio(new Episodio(1, "T2-Ep1", 15.0));
        t2.agregarEpisodio(new Episodio(2, "T2- Ep2", 25.0));

        Serie serie = new Serie("Lost", 50.00);
        serie.agregarTemporada(t1);
        serie.agregarTemporada(t2);

        System.out.println(serie.precio());
        System.out.println(documental.precio());

    }
}
