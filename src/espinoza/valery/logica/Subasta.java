package espinoza.valery.logica;

public class Subasta {

    private Usuario creador;
    private double precioMinimo;

    public Subasta() {
    }

    public Subasta(Usuario creador, double precioMinimo) {
        this.creador = creador;
        this.precioMinimo = precioMinimo;
    }

    public Usuario getCreador() {
        return creador;
    }

    public void setCreador(Usuario creador) {
        this.creador = creador;
    }

    public double getPrecioMinimo() {
        return precioMinimo;
    }

    public void setPrecioMinimo(double precioMinimo) {
        this.precioMinimo = precioMinimo;
    }

    @Override
    public String toString() {
        return "Subasta creada por: " + creador.getNombreCompleto() +
                " Precio minimo: " + precioMinimo;
    }
}