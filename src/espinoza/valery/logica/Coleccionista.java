package espinoza.valery.logica;

import java.util.ArrayList;

public class Coleccionista extends Usuario {

    private int puntuacion;
    private String direccion;
    private ArrayList<String> intereses;

    public Coleccionista() {
        super();
        intereses = new ArrayList<>();
    }
}
