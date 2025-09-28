package edu.uptc.entidades;

public class Libro extends Documento {
    private String edicion;
    private String lugarPublicacion;
    private String editorial;

    public Libro(String edicion, String editorial, String lugarPublicacion, int anio, String apellidoAutor,
            String nombreAutor, int paginas, String titulo) {
        super(anio, apellidoAutor, nombreAutor, paginas, titulo);
        this.edicion = edicion;
        this.editorial = editorial;
        this.lugarPublicacion = lugarPublicacion;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    public String getLugarPublicacion() {
        return lugarPublicacion;
    }

    public void setLugarPublicacion(String lugarPublicacion) {
        this.lugarPublicacion = lugarPublicacion;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MemoriaConferencia{");
        sb.append("edicion=").append(edicion);
        sb.append(", lugarPublicacion=").append(lugarPublicacion);
        sb.append(", editorial=").append(editorial);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public String crearBibliografia() {
        String partes[] = this.getNombreAutor().trim().split(" ");
        String iniciales = "";
        for (String parte : partes) {
            iniciales += parte + " ";
        }
        return iniciales + " " + this.getApellidoAutor() + ", " + "<html> <i> "
                    + this.getApellidoAutor() + " </i> </html> ." + this.getEdicion() + ". "
                    + this.getLugarPublicacion() + ": " + this.getEditorial() + ", "
                    + this.getAnio();
    }

}
