package Trabajo;

public final class App {  // final = no se puede heredar de esta clase

    // Atributos
    private String nombre;
    private String version;
    private double tamanoMB;      // tamaño en MB
    private boolean enEjecucion = false;

    // Constructor
    public App(String nombre, String version, double tamanoMB) {
        this.nombre = nombre;
        this.version = version;
        this.tamanoMB = tamanoMB;
    }

    public App(String whatsApp) {
    }

    // Métodos
    public String getNombre() {
        return nombre;
    }

    public void ejecutar() {
        if (!enEjecucion) {
            enEjecucion = true;
            System.out.println("Ejecutando " + nombre + " v" + version);
        } else {
            System.out.println(nombre + " ya está en ejecución.");
        }
    }

    public void cerrar() {
        if (enEjecucion) {
            enEjecucion = false;
            System.out.println(nombre + " cerrada.");
        } else {
            System.out.println(nombre + " no estaba ejecutándose.");
        }
    }

    // Método con switch (ejemplo útil para apps)
    public void mostrarEstado() {
        System.out.println("\n--- Estado de la app: " + nombre + " ---");
        System.out.println("Versión: " + version);
        System.out.println("Tamaño: " + tamanoMB + " MB");
        System.out.print("Estado: ");

        switch (enEjecucion ? 1 : 0) {
            case 1:
                System.out.println("EN EJECUCIÓN");
                break;
            case 0:
                System.out.println("CERRADA");
                break;
            default:
                System.out.println("Estado desconocido");
        }
        System.out.println("-------------------------------\n");
    }
}
