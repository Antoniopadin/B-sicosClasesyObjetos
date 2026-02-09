//Crea una clase Marcador con los atributos equipo local,
// equipo visitante, goles del local y goles del visitante.
//Añade métodos golLocal() y golVisitante() que incrementen los goles correspondientes,
// y un método resultado() que devuelva el resultado en formato “X - Y”.

public class Marcador {

    private String local;
    private String visitante;
    private int golesLocal;
    private int golesVisitante;

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getVisitante() {
        return visitante;
    }

    public void setVisitante(String visitante) {
        this.visitante = visitante;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        this.golesVisitante = golesVisitante;
    }
    }



