import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Artista artista1 = new Artista("Rosalía", "Pop experimental", 1200000);
        artista1.mostrarPerfil();

        Artista artista2 = new Artista();
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("\n🔧 Crear nuevo artista:");

            // Nombre
            String nombre;
            do {
                System.out.print("Ingrese el nombre del artista: ");
                nombre = sc.nextLine().trim();
                if (nombre.isEmpty()) {
                    System.out.println("El nombre no puede estar vacío.");
                }
            } while (nombre.isEmpty());
            artista2.setNombre(nombre);

            // Género
            String genero;
            do {
                System.out.print("Ingrese el género musical: ");
                genero = sc.nextLine().trim();
                if (genero.isEmpty()) {
                    System.out.println("El género no puede estar vacío.");
                }
            } while (genero.isEmpty());
            artista2.setGenero(genero);

            // Seguidores
            int seguidores = -1;
            while (seguidores < 0) {
                System.out.print("Ingrese la cantidad de seguidores: ");
                if (sc.hasNextInt()) {
                    seguidores = sc.nextInt();
                    if (seguidores < 0) {
                        System.out.println("La cantidad no puede ser negativa.");
                    }
                } else {
                    System.out.println("Entrada inválida. Debe ser un número entero.");
                    sc.next();
                }
            }
            artista2.setSeguidores(seguidores);
        }

        System.out.println("\n📄 Perfil del segundo artista:");
        artista2.mostrarPerfil();
    }
}

