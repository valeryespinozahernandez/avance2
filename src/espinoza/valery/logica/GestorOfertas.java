package espinoza.valery.logica;

import java.util.ArrayList;

public class GestorOfertas {

    private ArrayList<Oferta> listaOfertas;

    public GestorOfertas() {
        listaOfertas = new ArrayList<>();
    }

    public void crearOferta(Oferta oferta) {
        listaOfertas.add(oferta);
    }

    public ArrayList<Oferta> getListaOfertas() {
        return listaOfertas;
    }
}