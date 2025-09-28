package edu.uptc.entidades;

public abstract class Documento {
    private String titulo;
    private int anio;
    private int id;
    private static int contador = 100;
    private String nombreAutor;
    private String apellidoAutor;
    private int paginas;

    public Documento(int anio, String apellidoAutor, String nombreAutor, int paginas, String titulo) {
        this.anio = anio;
        this.apellidoAutor = apellidoAutor;
        this.id = contador++;
        this.nombreAutor = nombreAutor;
        this.paginas = paginas;
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Documento.contador = contador;
    }

    public String getNombreAutor() {
        return nombreAutor;
    }

    public void setNombreAutor(String nombreAutor) {
        this.nombreAutor = nombreAutor;
    }

    public String getApellidoAutor() {
        return apellidoAutor;
    }

    public void setApellidoAutor(String apellidoAutor) {
        this.apellidoAutor = apellidoAutor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    @Override
    public String toString() {
        return "Documento [titulo=" + titulo + ", anio=" + anio + ", id=" + id + ", nombreAutor=" + nombreAutor
                + ", apellidoAutor=" + apellidoAutor + ", paginas=" + paginas + "]";
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public abstract String crearBibliografia();
    
    
}
