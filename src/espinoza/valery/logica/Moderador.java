package espinoza.valery.logica;

public class Moderador extends Usuario {

    public Moderador() {
        super();
    }

    public Moderador(String nombreCompleto, String identificacion, String fechaNacimiento, int edad, String correo, String contrasena) {
        super(nombreCompleto, identificacion, fechaNacimiento, edad, correo, contrasena);
    }
}