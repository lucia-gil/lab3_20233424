import  java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Creo un evento
        Evento e1 = new Evento("Nombre del evento: Bienvenida Teleca", "Fecha del evento: 25 de mayo", 300);
        //Creo otro evento
        Evento e2 = new Evento("Nombre del evento: Fiesta del tricampeón", "Fecha del Evento: 30 de septiembre", 500 );
        //Creo un presidente
        Presidente presidente1 = new Presidente("Nombre del presidente: Leo Abanto", 1234567);
        //Creo un club
        Club clubTelecom = new Club ("Nombre del club: Club de los Telecos", 450, "Tipo de club: Privado", presidente1);

        //Muestro la info para verificar
        System.out.println(clubTelecom.getNombre());
        System.out.println(clubTelecom.getTipoClub());
        System.out.println(presidente1.getNombre());
        System.out.println(presidente1.getCodigoEstudiante());
        System.out.println(e1.getNombre());
        System.out.println(e1.getFecha());
    }
}
