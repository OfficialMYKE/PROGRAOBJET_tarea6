public class Artista {
    private String nombre;
    private String genero;
    private int seguidores;

    // Constructor vacío
    public Artista() {}

    // Constructor con parámetros
    public Artista(String nombre, String genero, int seguidores) {
        setNombre(nombre);
        setGenero(genero);
        setSeguidores(seguidores);
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getGenero() { return genero; }
    public int getSeguidores() { return seguidores; }

    // Setters con validación
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("Nombre no válido");
        } else {
            this.nombre = nombre;
        }
    }

    public void setGenero(String genero) {
        if (genero == null || genero.trim().isEmpty()) {
            System.out.println("Género no válido");
        } else {
            this.genero = genero;
        }
    }

    public void setSeguidores(int seguidores) {
        if (seguidores < 0) {
            System.out.println("Número de seguidores no válido");
        } else {
            this.seguidores = seguidores;
        }
    }

    public void ganarSeguidores(int cantidad) {
        if (cantidad > 0) {
            this.seguidores += cantidad;
        } else {
            System.out.println("Cantidad inválida para ganar seguidores.");
        }
    }

    public void mostrarPerfil() {
        System.out.println("🎤 Perfil del Artista:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Género: " + genero);
        System.out.println("Seguidores: " + seguidores);
    }

}