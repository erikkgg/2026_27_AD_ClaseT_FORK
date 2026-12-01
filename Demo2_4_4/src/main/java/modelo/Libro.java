package modelo;

public class Libro {
    private String isbn;
    private String titulo;
    private int anio;

    public Libro(String isbn, int anio, String titulo) {
        this.isbn = isbn;
        this.anio = anio;
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAnio() {
        return anio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

}
