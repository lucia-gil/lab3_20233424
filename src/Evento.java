public class Evento {
    private String nombre;
    private String fecha;
    private int cantidad_asistentes;

    public Evento(String nombre, String fecha, int cantidad_asistentes) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.cantidad_asistentes = cantidad_asistentes;
    }
    public String getNombre() {
        return nombre;

    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public int getCantidad_asistentes() {
        return cantidad_asistentes;
    }
    public void setCantidad_asistentes(int cantidad_asistentes) {
        this.cantidad_asistentes = cantidad_asistentes;
    }
}
