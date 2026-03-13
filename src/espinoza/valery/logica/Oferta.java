package espinoza.valery.logica;

public class Oferta {

    private String nombreOferente;
    private int puntuacionOferente;
    private double precioOfertado;

    public Oferta() {
    }

    public Oferta(String nombreOferente, int puntuacionOferente, double precioOfertado) {
        this.nombreOferente = nombreOferente;
        this.puntuacionOferente = puntuacionOferente;
        this.precioOfertado = precioOfertado;
    }

    public String getNombreOferente() {
        return nombreOferente;
    }

    public void setNombreOferente(String nombreOferente) {
        this.nombreOferente = nombreOferente;
    }

    public int getPuntuacionOferente() {
        return puntuacionOferente;
    }

    public void setPuntuacionOferente(int puntuacionOferente) {
        this.puntuacionOferente = puntuacionOferente;
    }

    public double getPrecioOfertado() {
        return precioOfertado;
    }

    public void setPrecioOfertado(double precioOfertado) {
        this.precioOfertado = precioOfertado;
    }

    @Override
    public String toString() {
        return nombreOferente + " ofrecio: " + precioOfertado;
    }
}