import java.util.ArrayList;

public class Club {
    //atributos
    private String nombre;
    private int cantidad_miembros;
    private String tipoClub;
    private ArrayList<Evento> listaEventos;

    // atributos que son otras clases (asociacio)
    private Presidente presidente;

    public Club(String nombre, int cantidad_miembros, String tipoClub, Presidente presidente) {
        this.nombre = nombre;
        this.cantidad_miembros = cantidad_miembros;
        this.tipoClub = tipoClub;
        this.presidente = presidente;
        //inicializo  la lista
        this.listaEventos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getCantidad_miembros() {
        return cantidad_miembros;
    }
    public void setCantidad_miembros(int cantidad_miembros) {
        this.cantidad_miembros = cantidad_miembros;
    }
    public String getTipoClub() {
        return tipoClub;
    }
    public void setTipoClub(String tipoClub) {
        this.tipoClub = tipoClub;
    }
    public ArrayList<Evento> getListaEventos() {
        return listaEventos;
    }
    public void setListaEventos(ArrayList<Evento> listaEventos) {
        this.listaEventos = listaEventos;
    }
    public Presidente getPresidente() {
        return presidente;
    }
    public void setPresidente(Presidente presidente) {
        this.presidente = presidente;
    }
}
