//Crea una clase CancionStats con los atributos título y número de reproducciones.
//Añade un método reproducir() que incremente en uno el número de reproducciones.

public class CancionStats {

    private String titulo;
    private int reproducciones;

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getReproducciones() {
        return reproducciones;
    }

    public void setReproducciones(int reproducciones) {
        this.reproducciones = reproducciones;
    }

    public void reproducir() {
        reproducciones++;
    }


}
