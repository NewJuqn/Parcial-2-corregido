package edu.uptc.servicios;

import java.util.ArrayList;

import edu.uptc.entidades.Articulo;
import edu.uptc.entidades.Documento;
import edu.uptc.entidades.Libro;
import edu.uptc.entidades.MemoriaConferencia;

public class ServiciosDocumentos implements IServicios{
    private ArrayList<Documento> documentos;

    public ServiciosDocumentos() {
        this.documentos = new ArrayList<>();
    }

    public Documento verificarSiExiste(String titulo) {
        for (Documento documento : documentos) {
            if (documento.getTitulo().equalsIgnoreCase(titulo)) {
                return documento;
            }
        }
        return null;
    }
    @Override
    public String crearDocumentoArticulo(int mes, String tituloAbreviado, int volumen, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo) {
        if (verificarSiExiste(titulo) == null) {
            documentos.add(
                    new Articulo(mes, tituloAbreviado, volumen, anio, apellidoAutor, nombreAutor, paginas, titulo));
            return "Articulo registrado exitosamente";
        } else {
            return "Documento ya creado (contiene el mismo titulo)";
        }

    }
    @Override
    public String crearDocumentoMemoria(String ciudad, String estado, String nombreCompletoConferencia, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo) {
        if (verificarSiExiste(titulo) == null) {
            documentos.add(new MemoriaConferencia(ciudad, estado, nombreCompletoConferencia, anio, apellidoAutor,
                    nombreAutor, paginas, titulo));
            return "Memoria de conferencia registrada exitosamente";
        } else {
            return "Docuemnto ya registrado (contiene el mismo titulo)";
        }
    }
    @Override
    public String crearDocumentoLibro(String edicion, String editorial, String lugarPublicacion, int anio,
            String apellidoAutor, String nombreAutor, int paginas, String titulo) {
        if (verificarSiExiste(titulo) == null) {
            documentos.add(
                    new Libro(edicion, editorial, lugarPublicacion, anio, apellidoAutor, nombreAutor, paginas, titulo));
            return "Libro registrado exitosamente";
        } else {
            return "Documento ya registrado (contiene el mismo titulo)";
        }
    }
    @Override
    public String verTodosDocs() {
        String todosDocs = "";
        for (Documento documento : documentos) {
            todosDocs += documento.toString();
        }
        return todosDocs;
    }
    public Documento verificarSiExiste(int id) {
        for (Documento documento : documentos) {
            if (documento.getId() == id) {
                return documento;
            }
        }
        return null;
    }
    @Override
    public String eliminarDoc(int id) {
        Documento documentoEliminar = verificarSiExiste(id);
        if (documentoEliminar != null) {
            documentos.remove(documentoEliminar);
            return "Eliminado correctamente";
        } else {
            return "No se encontro el documento";
        }
    }
    @Override
    public String actualizarDocs(int opcion, String cambio, int id) {
        Documento documentoActualizar = verificarSiExiste(id);
        if (documentoActualizar != null) {
            switch (opcion) {
                case 1:
                    documentoActualizar.setTitulo(cambio);
                    break;
                case 2:
                    documentoActualizar.setAnio(Integer.parseInt(cambio));
                    break;
                case 4:
                    documentoActualizar.setNombreAutor(cambio);
                    break;
                case 5:
                    documentoActualizar.setApellidoAutor(cambio);
                    break;
                case 6:
                    documentoActualizar.setPaginas(Integer.parseInt(cambio));
                    break;
                default:
                    break;
            }
            return "Cambio exitoso";
        } else {
            return "No se encontro el documento";
        }
    }
    @Override
    public String crearBibliografia(int id){
        Documento documentoBibliografia = verificarSiExiste(id);
        if (documentoBibliografia!=null) {
            return documentoBibliografia.crearBibliografia();
        }else{
            return "No se encontro el documento";
        }
    }   
    
}
