package com.duoconline.peliculas;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PeliculasController {

        public List<Peliculas> peliculas = new ArrayList<>();

        public PeliculasController() {
            peliculas.add(new Peliculas(1, "El Padrino", 1972, "Francis Ford Coppola", "Crimen, Drama", "La historia de la familia Corleone y su lucha por el poder en el mundo del crimen organizado."));
            peliculas.add(new Peliculas(2, "El Caballero Oscuro", 2008, "Christopher Nolan", "Acción, Crimen, Drama", "Batman se enfrenta a su mayor enemigo, el Joker, en una batalla por la ciudad de Gotham."));
            peliculas.add(new Peliculas(3, "Pulp Fiction", 1994, "Quentin Tarantino", "Crimen, Drama", "Una serie de historias entrelazadas que giran en torno a la vida de los criminales en Los Ángeles."));
            peliculas.add(new Peliculas(4, "Forrest Gump", 1994, "Robert Zemeckis", "Drama, Romance", "La vida de Forrest Gump, un hombre con un coeficiente intelectual bajo, pero con un corazón enorme, y su impacto en la historia de Estados Unidos."));
            peliculas.add(new Peliculas(5, "Inception", 2010, "Christopher Nolan", "Acción, Ciencia ficción, Thriller", "Un ladrón que roba secretos a través de la manipulación de los sueños es contratado para plantar una idea en la mente de un CEO."));
            peliculas.add(new Peliculas(6, "El Señor de los Anillos: El Retorno del Rey", 2003, "Peter Jackson", "Aventura, Fantasía", "La conclusión épica de la trilogía de El Señor de los Anillos, donde la comunidad del anillo se enfrenta a Sauron en una batalla final por la Tierra Media."));
            peliculas.add(new Peliculas(7, "La Lista de Schindler", 1993, "Steven Spielberg", "Biografía, Drama, Historia", "La historia real de Oskar Schindler, un empresario alemán que salvó a más de mil judíos durante el Holocausto."));
            peliculas.add(new Peliculas(8, "El Club de la Pelea", 1999, "David Fincher", "Drama", "Un hombre insomne y un vendedor de jabón forman un club de lucha clandestino que se convierte en algo mucho más grande."));
            
        }

        @GetMapping("/peliculas")
            public List<Peliculas> getPeliculas() {
                return peliculas;
        }   

        @GetMapping("/peliculas/{id}")
        public Peliculas getPeliculaById(@PathVariable int id) {
            for (Peliculas pelicula : peliculas) {
                if (pelicula.getId() == id) {
                    return pelicula;
                }
            }
            return null;
        }
        
}
