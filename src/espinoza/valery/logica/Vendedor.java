package espinoza.valery.logica;

public class Vendedor extends Usuario {

    private int puntuacion;
    private String direccion;

    public Vendedor() {
        super();
    }

    public Vendedor(String nombreCompleto, String identificacion, String fechaNacimiento, int edad, String correo, String contrasena, int puntuacion, String direccion) {
        super(nombreCompleto, identificacion, fechaNacimiento, edad, correo, contrasena);
        this.puntuacion = puntuacion;
        this.direccion = direccion;
    }
}
