public class Cancion {
    private String titulo;
    private double duracion; // en minutos
    private int reproducciones;

    // Constructor vacío
    public Cancion() {}

    // Constructor con parámetros
    public Cancion(String titulo, double duracion, int reproducciones) {
        setTitulo(titulo);
        setDuracion(duracion);
        setReproducciones(reproducciones);
    }

    // Getters
    public String getTitulo() { return titulo; }
    public double getDuracion() { return duracion; }
    public int getReproducciones() { return reproducciones; }

    // Setters con validación
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            System.out.println("Título no válido");
        } else {
            this.titulo = titulo;
        }
    }

    public void setDuracion(double duracion) {
        if (duracion <= 0) {
            System.out.println("Duración no válida");
        } else {
            this.duracion = duracion;
        }
    }

    public void setReproducciones(int reproducciones) {
        if (reproducciones < 0) {
            System.out.println("Número de reproducciones no válido");
        } else {
            this.reproducciones = reproducciones;
        }
    }

    public void reproducir() {
        this.reproducciones++;
    }

}