package edu.uptc.entidades;

public class Articulo extends Documento {
    private String tituloAbreviado;
    private int volumen;
    private int mes;

    public Articulo(int mes, String tituloAbreviado, int volumen, int anio, String apellidoAutor,
            String nombreAutor, int paginas, String titulo) {
        super(anio, apellidoAutor, nombreAutor, paginas, titulo);
        this.mes = mes;
        this.tituloAbreviado = tituloAbreviado;
        this.volumen = volumen;
    }

    public String getTituloAbreviado() {
        return tituloAbreviado;
    }

    public void setTituloAbreviado(String tituloAbreviado) {
        this.tituloAbreviado = tituloAbreviado;
    }

    public int getVolumen() {
        return volumen;
    }

    public void setVolumen(int volumen) {
        this.volumen = volumen;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    @Override
    public String toString() {
        return "Articulo [tituloAbreviado=" + tituloAbreviado + ", volumen=" + volumen + ", mes=" + mes + "]";
    }

    @Override
    public String crearBibliografia() {
        String partes[] = this.getNombreAutor().trim().split(" ");
        String iniciales = "";
        for (String parte : partes) {
            iniciales += parte + " ";
        }
        return iniciales + " " + this.getApellidoAutor() + ", " + "\"" + this.getTitulo() + "\", "
                + "<html> <i> " + this.getTituloAbreviado() + "</i> </html> ,"
                + this.getVolumen() + ", no." + this.getPaginas() + ", "
                + this.getMes() + " " + this.getAnio();
    }

}
