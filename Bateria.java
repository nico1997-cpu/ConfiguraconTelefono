package Trabajo;

public class Bateria {

    // Atributos
    private int capacidadMaxima;      // en mAh
    private int nivelActual;          // porcentaje actual (0-100)
    private final double VOLTAJE = 3.85;  // típico en celulares modernos (ejemplo de final)

    // Constructor
    public Bateria(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        this.nivelActual = 100;  // inicia al 100% por defecto
    }

    // Métodos
    public int getNivel() {
        return nivelActual;
    }

    // Simula el consumo de batería (por ejemplo al usar WiFi o pantalla)
    public void consumir(int porcentaje) {
        if (porcentaje < 0) {
            porcentaje = 0;
        }
        nivelActual -= porcentaje;
        if (nivelActual < 0) {
            nivelActual = 0;
        }
        System.out.println("Batería consumida. Nivel actual: " + nivelActual + "%");
    }

    // Recargar (simple)
    public void recargar() {
        nivelActual = 100;
        System.out.println("¡Batería recargada al 100%!");
    }

    // Método final (no se puede sobrescribir)
    public final double getVoltaje() {
        return VOLTAJE;
    }

    // Info completa
    public void mostrarInfo() {
        System.out.println("Capacidad: " + capacidadMaxima + " mAh");
        System.out.println("Nivel actual: " + nivelActual + "%");
        System.out.println("Voltaje: " + VOLTAJE + " V");
    }
}
