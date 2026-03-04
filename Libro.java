public class Libro {
    
    private String titulo;
    private String autor;
    private double precio;
    private String año;

    

    
    public Libro(String titulo, String autor, String año, double precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.año = año;
    }

    
    public double getPrecio() {
        return precio;
    }

    
    public String getInfo() {
        return "Título: " + titulo + " | Autor: " + autor + " | Año: " + año + " | Precio: $" + precio;
    }
}