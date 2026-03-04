import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Filas de la matrix: ");
        int filas = sc.nextInt();
        System.out.print("Columnas de la matrix: ");
        int columnas = sc.nextInt();

        
        Libreria miLibreria = new Libreria(filas, columnas);

    
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                sc.nextLine(); 
                System.out.println("\n--- Libro [" + i + "][" + j + "] ---");
                
                System.out.println("año publicacion: ");
                String R = sc.nextLine();


                System.out.print("Título: ");
                String t = sc.nextLine();
                
                System.out.print("Autor: ");
                String a = sc.nextLine();
                
                System.out.print("Precio: ");
                double p = sc.nextDouble();

                
                Libro nuevo = new Libro(t, a, R, p);
                miLibreria.colocarLibro(i, j, nuevo);
            }
        }
        
        Libro resultado = miLibreria.encontrarLibroMasCaro();

    
        if (resultado != null) {
            System.out.println("\n========================================");
            System.out.println("EL LIBRO MÁS CARO ES:");
            System.out.println(resultado.getInfo());
            System.out.println("========================================");
        } else {
            System.out.println("No hay libros registrados.");
        }
        
        sc.close();
    }
}