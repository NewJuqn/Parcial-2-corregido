package edu.uptc.entidades;

public class MemoriaConferencia extends Documento {
    private String nombreCompletoConferencia;
    private String ciudad;
    private String estado;

    public MemoriaConferencia(String ciudad, String estado, String nombreCompletoConferencia, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo) {
        super(anio, apellidoAutor, nombreAutor, paginas, titulo);
        this.ciudad = ciudad;
        this.estado = estado;
        this.nombreCompletoConferencia = nombreCompletoConferencia;
    }

    public String getNombreCompletoConferencia() {
        return nombreCompletoConferencia;
    }

    public void setNombreCompletoConferencia(String nombreCompletoConferencia) {
        this.nombreCompletoConferencia = nombreCompletoConferencia;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Libro{");
        sb.append("nombreCompletoConferencia=").append(nombreCompletoConferencia);
        sb.append(", ciudad=").append(ciudad);
        sb.append(", estado=").append(estado);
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
        return iniciales + " " + this.getApellidoAutor() + ", " + "\"" + this.getTitulo() + "\" in "
                + this.getNombreCompletoConferencia() + ", "
                + this.getCiudad() + ", " + this.getEstado() + " " + this.getAnio() + " pp."
                + this.getPaginas();
    }

}
