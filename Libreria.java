public class Libreria {
    
    private Libro[][] estanteria;

    
    public Libreria(int filas, int columnas) {
        estanteria = new Libro[filas][columnas];
    }

    
    public void colocarLibro(int f, int c, Libro libro) {
        estanteria[f][c] = libro;
    }

    
    public Libro encontrarLibroMasCaro() {
        
        Libro masCaro = null;

        
        for (int i = 0; i < estanteria.length; i++) {
            
            for (int j = 0; j < estanteria[i].length; j++) {
                
                
                if (estanteria[i][j] != null) {
                    
                    if (masCaro == null || estanteria[i][j].getPrecio() > masCaro.getPrecio()) {
                    
                        masCaro = estanteria[i][j];
                    }
                }
            }
        }
        
        return masCaro;
    }
}