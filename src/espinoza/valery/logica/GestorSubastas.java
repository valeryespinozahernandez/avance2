package espinoza.valery.logica;

import java.util.ArrayList;

public class GestorSubastas {

    private ArrayList<Subasta> listaSubastas;

    public GestorSubastas() {
        listaSubastas = new ArrayList<>();
    }

    public void crearSubasta(Subasta subasta) {
        listaSubastas.add(subasta);
    }

    public ArrayList<Subasta> getListaSubastas() {
        return listaSubastas;
    }
}