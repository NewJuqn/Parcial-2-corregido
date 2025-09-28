package edu.uptc.GUI;

import javax.swing.JOptionPane;

import edu.uptc.controlador.Controlador;
import edu.uptc.entidades.Documento;

public class Gui {
    private Controlador controlador;

    public Gui(Controlador controlador) {
        this.controlador = new Controlador();
    }

    public void iniciar() {
        int opcion = 0;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog("""
                    1. Registrar documentos
                    2. Ver documentos
                    3. Buscar por id
                    4. Actualizar documento
                    5. Eliminar documento
                    6. Generacion bibliografia
                    7. Salir
                    """));
            switch (opcion) {
                case 1:
                    guiRegistrarDocumento();
                    break;
                case 2:
                    guiVerDocs();
                    break;
                case 3:
                    guiBuscarPorId();
                    break;
                case 4:
                    guiActualizarDocs();
                    break;
                case 5:
                    guiEliminarDoc();
                    break;
                case 6:
                    guiGeneracionBibliografia();
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null, "Saliendo...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Error");
                    break;
            }
        } while (opcion != 7);
    }

    public void guiRegistrarDocumento() {
        int opcionRegistrar = 0;
        do {
            opcionRegistrar = Integer.parseInt(JOptionPane.showInputDialog("""
                    1. Articulo
                    2. Libro
                    3. Memoria
                    4. Salir
                    """));
            switch (opcionRegistrar) {
                case 1:
                    try {
                        String titulo = JOptionPane.showInputDialog(null,
                                "Ingrese el título del artículo:",
                                "Crear Artículo",
                                JOptionPane.QUESTION_MESSAGE);

                        if (titulo == null || titulo.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(null, "El título es obligatorio",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        String nombreAutor = JOptionPane.showInputDialog(null,
                                "Ingrese el nombre del autor:",
                                "Crear Artículo",
                                JOptionPane.QUESTION_MESSAGE);

                        String apellidoAutor = JOptionPane.showInputDialog(null,
                                "Ingrese el apellido del autor:",
                                "Crear Artículo",
                                JOptionPane.QUESTION_MESSAGE);

                        int paginas = Integer.parseInt(JOptionPane.showInputDialog(
                                "Ingrese el numero de paginas:",
                                JOptionPane.QUESTION_MESSAGE));
                        if (paginas <= 0) {
                            JOptionPane.showMessageDialog(null, "Paginas debe ser positivo",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        String tituloAbreviado = JOptionPane.showInputDialog(null,
                                "Ingrese el título abreviado de la revista:",
                                "Crear Artículo",
                                JOptionPane.QUESTION_MESSAGE);

                        int volumen = Integer.parseInt(JOptionPane.showInputDialog(
                                "Ingrese el numero de volumen:",
                                JOptionPane.QUESTION_MESSAGE));
                        int anio = Integer
                                .parseInt(JOptionPane.showInputDialog("Ingrese el año:",
                                        JOptionPane.QUESTION_MESSAGE));
                        int mes = Integer
                                .parseInt(JOptionPane.showInputDialog("Ingrese el mes:",
                                        JOptionPane.QUESTION_MESSAGE));

                        if (mes < 1 || mes > 12) {
                            JOptionPane.showMessageDialog(null,
                                    "Mes debe estar entre 1 y 12", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        String resultado = controlador.crearDocumentoArticulo(mes,
                                tituloAbreviado, volumen, anio,
                                apellidoAutor, nombreAutor, paginas, titulo);
                        JOptionPane.showMessageDialog(null, resultado, "Resultado",
                                JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null,
                                "Error inesperado: " + e.getMessage(), "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                case 2:
                    try {
                        String titulo = JOptionPane.showInputDialog(null,
                                "Ingrese el título de la memoria:",
                                "Crear Memoria de Conferencia",
                                JOptionPane.QUESTION_MESSAGE);

                        if (titulo == null || titulo.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(null, "El título es obligatorio",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        String nombreAutor = JOptionPane.showInputDialog(null,
                                "Ingrese el nombre del autor:",
                                "Crear Memoria de Conferencia",
                                JOptionPane.QUESTION_MESSAGE);

                        String apellidoAutor = JOptionPane.showInputDialog(null,
                                "Ingrese el apellido del autor:",
                                "Crear Memoria de Conferencia",
                                JOptionPane.QUESTION_MESSAGE);

                        String nombreCompletoConferencia = JOptionPane.showInputDialog(null,
                                "Ingrese el nombre completo de la conferencia:",
                                "Crear Memoria de Conferencia",
                                JOptionPane.QUESTION_MESSAGE);

                        String ciudad = JOptionPane.showInputDialog(null,
                                "Ingrese la ciudad de la conferencia:",
                                "Crear Memoria de Conferencia",
                                JOptionPane.QUESTION_MESSAGE);

                        String estado = JOptionPane.showInputDialog(null,
                                "Ingrese el estado (opcional, puede dejarlo vacío):",
                                "Crear Memoria de Conferencia",
                                JOptionPane.QUESTION_MESSAGE);

                        int paginas = 0;
                        try {
                            String paginasStr = JOptionPane.showInputDialog(null,
                                    "Ingrese el número de páginas:",
                                    "Crear Memoria de Conferencia",
                                    JOptionPane.QUESTION_MESSAGE);
                            paginas = Integer.parseInt(paginasStr);
                            if (paginas <= 0) {
                                JOptionPane.showMessageDialog(null,
                                        "Las páginas deben ser un número positivo",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null,
                                    "Número de páginas inválido", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        int anio = 0;
                        try {
                            String anioStr = JOptionPane.showInputDialog(null,
                                    "Ingrese el año (ej: 2024):",
                                    "Crear Memoria de Conferencia",
                                    JOptionPane.QUESTION_MESSAGE);
                            anio = Integer.parseInt(anioStr);
                            if (anio < 1900 || anio > 2030) {
                                JOptionPane.showMessageDialog(null,
                                        "Año debe estar entre 1900 y 2030",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Año inválido", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        String resultado = controlador.crearDocumentoMemoria(ciudad, estado,
                                nombreCompletoConferencia,
                                anio,
                                apellidoAutor, nombreAutor, paginas, titulo);

                        JOptionPane.showMessageDialog(null, resultado, "Resultado",
                                JOptionPane.INFORMATION_MESSAGE);

                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null,
                                "Error inesperado: " + e.getMessage(), "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                case 3:
                    try {
                        String titulo = JOptionPane.showInputDialog(null,
                                "Ingrese el título del libro:",
                                "Crear Libro",
                                JOptionPane.QUESTION_MESSAGE);

                        if (titulo == null || titulo.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(null, "El título es obligatorio",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        String nombreAutor = JOptionPane.showInputDialog(null,
                                "Ingrese el nombre del autor:",
                                "Crear Libro",
                                JOptionPane.QUESTION_MESSAGE);

                        String apellidoAutor = JOptionPane.showInputDialog(null,
                                "Ingrese el apellido del autor:",
                                "Crear Libro",
                                JOptionPane.QUESTION_MESSAGE);

                        String editorial = JOptionPane.showInputDialog(null,
                                "Ingrese la editorial:",
                                "Crear Libro",
                                JOptionPane.QUESTION_MESSAGE);

                        String lugarPublicacion = JOptionPane.showInputDialog(null,
                                "Ingrese el lugar de publicación:",
                                "Crear Libro",
                                JOptionPane.QUESTION_MESSAGE);

                        String edicion = JOptionPane.showInputDialog(null,
                                "Ingrese la edición (opcional, puede dejarlo vacío):",
                                "Crear Libro",
                                JOptionPane.QUESTION_MESSAGE);
                        int paginas = 0;
                        try {
                            String paginasStr = JOptionPane.showInputDialog(null,
                                    "Ingrese el número de páginas:",
                                    "Crear Libro",
                                    JOptionPane.QUESTION_MESSAGE);
                            paginas = Integer.parseInt(paginasStr);
                            if (paginas <= 0) {
                                JOptionPane.showMessageDialog(null,
                                        "Las páginas deben ser un número positivo",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null,
                                    "Número de páginas inválido", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        int anio = 0;
                        try {
                            String anioStr = JOptionPane.showInputDialog(null,
                                    "Ingrese el año (ej: 2024):",
                                    "Crear Libro",
                                    JOptionPane.QUESTION_MESSAGE);
                            anio = Integer.parseInt(anioStr);
                            if (anio < 1900 || anio > 2030) {
                                JOptionPane.showMessageDialog(null,
                                        "Año debe estar entre 1900 y 2030",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Año inválido", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        String resultado = controlador.crearDocumentoLibro(edicion, editorial,
                                lugarPublicacion, anio,
                                apellidoAutor, nombreAutor, paginas, titulo);

                        JOptionPane.showMessageDialog(null, resultado, "Resultado",
                                JOptionPane.INFORMATION_MESSAGE);

                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null,
                                "Error inesperado: " + e.getMessage(), "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Saliendo...");
                    break;
                default:
                    break;
            }
        } while (opcionRegistrar != 4);
    }

    public void guiVerDocs(){
        JOptionPane.showMessageDialog(null, controlador.verTodosDocs());
    }

    public void guiBuscarPorId(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID:"));
        if (id<100) {
            JOptionPane.showMessageDialog(null, "ID incorrecto");
            return;
        }
        Documento documentoEncontrado = controlador.verificarSiExiste(id);
        if (documentoEncontrado!=null) {
            JOptionPane.showMessageDialog(null, documentoEncontrado.toString());
        }else{
            JOptionPane.showMessageDialog(null, "ID no encontrado");
        }
    }
    public void guiActualizarDocs(){
        int id = Integer.parseInt(JOptionPane.showInputDialog(controlador.verTodosDocs()+"\nIngrese el ID:"));
        if (id<100) {
            JOptionPane.showMessageDialog(null, "ID incorrecto");
            return;
        }
        int opcionActualizar = 0;
        do {
            opcionActualizar = Integer.parseInt(JOptionPane.showInputDialog("""
                1. Titulo
                2. Año
                3. Nombre de autor
                4. Apellido de autor
                5. Paginas
                    """));
            String cambio = JOptionPane.showInputDialog("Ingrese la modificacion:");
            JOptionPane.showMessageDialog(null, controlador.actualizarDocs(opcionActualizar, cambio, id));
        } while (opcionActualizar!=4);
    }
    public void guiEliminarDoc(){
        int id = Integer.parseInt(JOptionPane.showInputDialog(controlador.verTodosDocs()+"\n"+"Ingrese el ID:"));
        if (id<100) {
            JOptionPane.showMessageDialog(null, "ID incorrecto");
            return;
        }
        JOptionPane.showMessageDialog(null, controlador.eliminarDoc(id));
    }
    public void guiGeneracionBibliografia(){
        int id = Integer.parseInt(JOptionPane.showInputDialog(controlador.verTodosDocs()+"\nIngrese el ID:"));
        if (id<100) {
            JOptionPane.showMessageDialog(null, "ID incorrecto");
            return;
        }
        JOptionPane.showMessageDialog(null, controlador.crearBibliografia(id));
    }
}
