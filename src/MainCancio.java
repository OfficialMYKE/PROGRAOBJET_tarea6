import java.util.Scanner;

public class MainCancio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Artista artista = null;
        Cancion cancion = null;
        int opcion;

        do {
            System.out.println("\n🎵 MENÚ PRINCIPAL");
            System.out.println("1. Registrar artista");
            System.out.println("2. Registrar canción");
            System.out.println("3. Aumentar seguidores");
            System.out.println("4. Reproducir canción");
            System.out.println("5. Mostrar información general");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            while (!sc.hasNextInt()) {
                System.out.println("⚠️ Entrada inválida. Debe ser un número.");
                sc.next(); // limpiar entrada
            }
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar salto de línea

            switch (opcion) {
                case 1:
                    artista = new Artista();
                    System.out.print("Nombre del artista: ");
                    String nombre = sc.nextLine().trim();
                    while (nombre.isEmpty()) {
                        System.out.print("⚠️ Nombre no válido. Intente de nuevo: ");
                        nombre = sc.nextLine().trim();
                    }
                    artista.setNombre(nombre);

                    System.out.print("Género musical: ");
                    String genero = sc.nextLine().trim();
                    while (genero.isEmpty()) {
                        System.out.print("⚠️ Género no válido. Intente de nuevo: ");
                        genero = sc.nextLine().trim();
                    }
                    artista.setGenero(genero);

                    System.out.print("Cantidad de seguidores: ");
                    int seguidores = -1;
                    while (seguidores < 0 || !sc.hasNextInt()) {
                        if (sc.hasNextInt()) {
                            seguidores = sc.nextInt();
                            if (seguidores < 0) System.out.println("⚠️ No puede ser negativo.");
                        } else {
                            System.out.println("⚠️ Entrada inválida.");
                            sc.next();
                        }
                    }
                    artista.setSeguidores(seguidores);
                    sc.nextLine(); // limpiar salto
                    break;

                case 2:
                    cancion = new Cancion();
                    System.out.print("Título de la canción: ");
                    String titulo = sc.nextLine().trim();
                    while (titulo.isEmpty()) {
                        System.out.print("⚠️ Título no válido. Intente de nuevo: ");
                        titulo = sc.nextLine().trim();
                    }
                    cancion.setTitulo(titulo);

                    System.out.print("Duración (minutos): ");
                    double duracion = -1;
                    while (duracion <= 0 || !sc.hasNextDouble()) {
                        if (sc.hasNextDouble()) {
                            duracion = sc.nextDouble();
                            if (duracion <= 0) System.out.println("⚠️ Duración no válida.");
                        } else {
                            System.out.println("⚠️ Entrada inválida.");
                            sc.next();
                        }
                    }
                    cancion.setDuracion(duracion);

                    System.out.print("Reproducciones iniciales: ");
                    int reproducciones = -1;
                    while (reproducciones < 0 || !sc.hasNextInt()) {
                        if (sc.hasNextInt()) {
                            reproducciones = sc.nextInt();
                            if (reproducciones < 0) System.out.println("⚠️ No puede ser negativo.");
                        } else {
                            System.out.println("⚠️ Entrada inválida.");
                            sc.next();
                        }
                    }
                    cancion.setReproducciones(reproducciones);
                    sc.nextLine(); // limpiar salto
                    break;

                case 3:
                    if (artista != null) {
                        System.out.print("Cantidad de nuevos seguidores: ");
                        int nuevos = sc.nextInt();
                        artista.ganarSeguidores(nuevos);
                        sc.nextLine();
                    } else {
                        System.out.println("⚠️ Primero registre un artista.");
                    }
                    break;

                case 4:
                    if (cancion != null) {
                        cancion.reproducir();
                        System.out.println("🎶 Canción reproducida. Total: " + cancion.getReproducciones());
                    } else {
                        System.out.println("⚠️ Primero registre una canción.");
                    }
                    break;

                case 5:
                    if (artista != null) {
                        artista.mostrarPerfil();
                    } else {
                        System.out.println("⚠️ No hay artista registrado.");
                    }
                    if (cancion != null) {
                        System.out.println("🎼 Información de la canción:");
                        System.out.println("Título: " + cancion.getTitulo());
                        System.out.println("Duración: " + cancion.getDuracion() + " min");
                        System.out.println("Reproducciones: " + cancion.getReproducciones());
                    } else {
                        System.out.println("⚠️ No hay canción registrada.");
                    }
                    break;

                case 0:
                    System.out.println("👋 Saliendo del programa...");
                    break;

                default:
                    System.out.println("⚠️ Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}