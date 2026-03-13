package espinoza.valery.ui;

import espinoza.valery.logica.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private Scanner scanner;
    private GestorUsuarios gestorUsuarios;

    private ArrayList<Subasta> listaSubastas;
    private ArrayList<Oferta> listaOfertas;

    public Menu() {

        scanner = new Scanner(System.in);
        gestorUsuarios = new GestorUsuarios();

        listaSubastas = new ArrayList<>();
        listaOfertas = new ArrayList<>();
    }

    public void mostrarMenu() {

        int opcion = 0;

        while (opcion != 7) {

            System.out.println("\n----- MENU -----");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Crear subasta");
            System.out.println("4. Listar subastas");
            System.out.println("5. Crear oferta");
            System.out.println("6. Listar ofertas");
            System.out.println("7. Salir");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    registrarUsuario();
                    break;

                case 2:
                    listarUsuarios();
                    break;

                case 3:
                    crearSubasta();
                    break;

                case 4:
                    listarSubastas();
                    break;

                case 5:
                    crearOferta();
                    break;

                case 6:
                    listarOfertas();
                    break;

                case 7:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }
        }
    }

    private void registrarUsuario() {

        System.out.println("Nombre:");
        String nombre = scanner.nextLine();

        System.out.println("Correo:");
        String correo = scanner.nextLine();

        System.out.println("ID:");
        String id = scanner.nextLine();

        Usuario usuario = new Usuario(nombre, id, "2000", 20, correo, "123");

        gestorUsuarios.registrarUsuario(usuario);

        System.out.println("Usuario registrado.");
    }

    private void listarUsuarios() {

        for (Usuario u : gestorUsuarios.getListaUsuarios()) {
            System.out.println(u);
        }
    }

    private void crearSubasta() {

        System.out.println("ID del creador:");
        String id = scanner.nextLine();

        Usuario creador = buscarUsuario(id);

        if (creador == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.println("Precio minimo:");
        double precio = scanner.nextDouble();
        scanner.nextLine();

        Subasta subasta = new Subasta();
        subasta.setCreador(creador); // ✔ AHORA CORRECTO
        subasta.setPrecioMinimo(precio);

        listaSubastas.add(subasta);

        System.out.println("Subasta creada.");
    }

    private void listarSubastas() {

        for (Subasta s : listaSubastas) {
            System.out.println(s);
        }
    }

    private void crearOferta() {

        System.out.println("Nombre del oferente:");
        String nombre = scanner.nextLine();

        System.out.println("Precio ofertado:");
        double precio = scanner.nextDouble();
        scanner.nextLine();

        Oferta oferta = new Oferta();
        oferta.setNombreOferente(nombre);
        oferta.setPrecioOfertado(precio);

        listaOfertas.add(oferta);

        System.out.println("Oferta creada.");
    }

    private void listarOfertas() {

        for (Oferta o : listaOfertas) {
            System.out.println(o);
        }
    }

    // 🔥 MÉTODO NUEVO (IMPORTANTE)
    private Usuario buscarUsuario(String id) {

        for (Usuario u : gestorUsuarios.getListaUsuarios()) {
            if (u.getIdentificacion().equals(id)) {
                return u;
            }
        }
        return null;
    }
}
