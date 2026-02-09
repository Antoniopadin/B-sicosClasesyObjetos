//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Ejercicio 1 Cancion
        // Crea una segunda clase con un método main desde la que se creen dos objetos Cancion,
        //  se seteen todos sus atributos,
        //  se muestren sus datos por pantalla usando los getters y se modifique la duración
        //  de una de ellas usando el setter. A continuación, imprime el título de la canción más larga.

        Cancion c1 = new Cancion();
        Cancion c2 = new Cancion();

        c1.setTitulo("Imagin");
        c1.setArtista("John Lennon");
        c1.setDuracion(183);

        c2.setTitulo("Bohemian Rhapsody");
        c2.setArtista("Queen");
        c2.setDuracion(354);

        System.out.println(c1.getTitulo());
        System.out.println(c2.getTitulo());

        c1.setDuracion(200);

        if (c1.getDuracion() > c2.getDuracion()) {
            System.out.println("La más larga es " + c1.getTitulo());
        } else {
            System.out.println("La más larga es " + c2.getTitulo());
        }


        //Ejercicio 2 Pelicula Desde una clase con main, crea un objeto Pelicula,
        // setea todos sus datos, muestra todos sus datos y modifica el director
        // usando el setter para que esté escrito en mayúsculas ("toUpperCase()"), .

        Pelicula p = new Pelicula();

        p.setTitulo("Inception");
        p.setDirector("Christofer Nolan");
        p.setAnhoestreno(2010);
        p.setDuracion(148);

        System.out.println(p.getTitulo());
        System.out.println(p.getDirector());
        System.out.println(p.getAnhoestreno());
        System.out.println(p.getDuracion());

        p.setDirector(p.getDirector().toUpperCase());
        System.out.println(p.getDirector());


        //Ejercicio 3 Youtuber
        // Desde la clase principal, crea tres objetos Youtuber,
        // setéalos e imprime y actualiza el número de suscriptores de uno de ellos.

        Youtuber y1 = new Youtuber();
        Youtuber y2 = new Youtuber();
        Youtuber y3 = new Youtuber();

        y1.setSuscriptores(100000);
        System.out.println("EL número de suscriptores era " + y1.getSuscriptores());

        y1.setSuscriptores(120000);
        System.out.println("El número de suscriptores es " + y1.getSuscriptores());


        //Ejercicio 4 JugadorFutbol
        //Desde la clase principal, crea tres objetos Youtuber,
        // setéalos e imprime y actualiza el número de suscriptores de uno de ellos.

        JugadorFutbol jugador = new JugadorFutbol();

        jugador.setNombre("Messi");
        jugador.setEquipo("PSG");
        jugador.setDorsal(30);
        jugador.setPosicion("Extremo derecho");

        System.out.println(jugador.getNombre());
        System.out.println(jugador.getEquipo());
        System.out.println(jugador.getDorsal());
        System.out.println(jugador.getPosicion());

        jugador.setEquipo("Inter Miami");
        jugador.setDorsal(10);

        System.out.println(jugador.getEquipo());
        System.out.println(jugador.getDorsal());


        //Ejercicio 5 Skin
        // Desde el main, crea dos skins y modifica la rareza y el precio de una de ellas.

        Skin s1 = new Skin();
        Skin s2 = new Skin();

        s1.setNombre("Dragón");
        s1.setRareza("Épica");
        s1.setPrecio(1500);

        s2.setNombre("Fénix");
        s2.setRareza("Legendaria");
        s2.setPrecio(3000);

        s2.setRareza("Mítica");
        s2.setPrecio(4000);


        //Ejercicio 6 Pokemon
        //Desde la clase principal, crea un Pokémon y modifica su nivel y su vida utilizando los setters.

        Pokemon pok = new Pokemon();

        pok.setNombre("Pikachu");
        pok.setTipo("Eléctrico");
        pok.setNivel(5);
        pok.setVida(100);

        pok.setNivel(10);
        pok.setVida(120);


        //Ejercicio 7 Manga
        //Desde el main, crea un manga, muestra su información y márcalo como leído.

        Manga m = new Manga();

        m.setTitulo("One Piece");
        m.setAutor("Eiichiro Oda");
        m.setVolumen(1);
        m.setLeido(false);

        System.out.println(m.getTitulo());
        System.out.println(m.isLeido());

        m.setLeido(true);


        //Ejercicio 8 EquipoEsports
        //Desde la clase principal, crea un equipo y modifica su ranking.

        EquipoEsports e = new EquipoEsports();

        e.setNombre("G2");
        e.setJuego("League of Legends");
        e.setPais("España");
        e.setRanking(5);

        e.setRanking(3);


        //Ejercicio 9 CancionStats
        // Desde la clase con main, simula varias reproducciones de una canción en un bucle con dicha función,
        // y muestra el total usando el getter del objeto.

        CancionStats c = new CancionStats();
        c.setTitulo("Imagine");
        c.setReproducciones(0);

        for (int i = 0; i < 5; i++) {
            c.reproducir();
        }

        System.out.println("Reproducciones: " + c.getReproducciones());


        //Ejercicio 10 Marcador
        //Desde el main, simula un partido y muestra el resultado final.



    }
}
