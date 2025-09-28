package edu.uptc.controlador;

import edu.uptc.entidades.Documento;
import edu.uptc.servicios.ServiciosDocumentos;

public class Controlador {
    private ServiciosDocumentos servicio;

    public Controlador() {
        this.servicio = new ServiciosDocumentos();
    }

    public Documento verificarSiExiste(String titulo) {
        return servicio.verificarSiExiste(titulo);
    }

    public String crearDocumentoArticulo(int mes, String tituloAbreviado, int volumen, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo) {
        return servicio.crearDocumentoArticulo(mes, tituloAbreviado, volumen, anio, apellidoAutor, nombreAutor, paginas,
                titulo);
    }

    public String crearDocumentoMemoria(String ciudad, String estado, String nombreCompletoConferencia, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo) {
        return servicio.crearDocumentoMemoria(ciudad, estado, nombreCompletoConferencia, anio, apellidoAutor,
                nombreAutor,
                paginas, titulo);
    }

    public String crearDocumentoLibro(String edicion, String editorial, String lugarPublicacion, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo) {
        return servicio.crearDocumentoLibro(edicion, editorial, lugarPublicacion, anio, apellidoAutor, nombreAutor,
                paginas, titulo);
    }

    public String verTodosDocs() {
        return servicio.verTodosDocs();
    }

    public Documento verificarSiExiste(int id) {
        return servicio.verificarSiExiste(id);
    }

    public String eliminarDoc(int id) {
        return servicio.eliminarDoc(id);
    }

    public String actualizarDocs(int opcion, String cambio, int id) {
        return servicio.actualizarDocs(opcion, cambio, id);
    }

    public String crearBibliografia(int id) {
        return servicio.crearBibliografia(id);
    }
}
