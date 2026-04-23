public class Presidente {
    private String nombre;
    private int codigoEstudiante;

    public Presidente(String nombre, int codigoEstudiante) {
        this.nombre = nombre;
        this.codigoEstudiante = codigoEstudiante;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getCodigoEstudiante() {
        return codigoEstudiante;
    }
    public void setCodigoEstudiante(int codigoEstudiante) {
        this.codigoEstudiante = codigoEstudiante;
    }
}
