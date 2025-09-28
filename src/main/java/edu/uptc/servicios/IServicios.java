package edu.uptc.servicios;

public interface IServicios {
    String crearDocumentoArticulo (int mes, String tituloAbreviado, int volumen, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo);

    String crearDocumentoMemoria(String ciudad, String estado, String nombreCompletoConferencia, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo);

    String crearDocumentoLibro(String edicion, String editorial, String lugarPublicacion, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo);
    String verTodosDocs();

    String eliminarDoc(int id);

    String actualizarDocs(int opcion, String cambio, int id);

    String crearBibliografia(int id);
}
