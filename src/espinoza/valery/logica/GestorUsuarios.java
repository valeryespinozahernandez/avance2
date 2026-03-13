package espinoza.valery.logica;

import java.util.ArrayList;

public class GestorUsuarios {

    private ArrayList<Usuario> listaUsuarios;

    public GestorUsuarios() {
        listaUsuarios = new ArrayList<>();
    }

    public void registrarUsuario(Usuario usuario) {
        listaUsuarios.add(usuario);
    }

    public ArrayList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public boolean existeModerador() {
        for (Usuario u : listaUsuarios) {
            if (u instanceof Moderador) {
                return true;
            }
        }
        return false;
    }
}
