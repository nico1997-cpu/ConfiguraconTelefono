package Trabajo;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Creamos un smartphone
        Smartphone miTelefono = new Smartphone("Xiaomi", "Redmi Note 13", 5000, "XID-456", "Android 14");

        miTelefono.encender();
        miTelefono.mostrarBateria();

        // Instalamos una app (agregación)
        App whatsapp = new App("WhatsApp");
        miTelefono.instalarApp(whatsapp);

        int opcion;
        do {
            System.out.println("\n=== MENÚ DE CONFIGURACIONES ===");
            System.out.println("1. Ver configuraciones actuales");
            System.out.println("2. Activar/Desactivar WiFi");
            System.out.println("3. Activar/Desactivar Bluetooth");
            System.out.println("4. Cambiar Modo Oscuro");
            System.out.println("5. Ajustar brillo de pantalla");
            System.out.println("6. Tomar foto (solo smartphone)");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    miTelefono.mostrarConfiguraciones();
                    break;

                case 2:
                    System.out.print("¿Activar WiFi? (sí/no): ");
                    String respWifi = scanner.nextLine().trim().toLowerCase();
                    boolean activarWifi = respWifi.equals("sí") || respWifi.equals("si") || respWifi.equals("s");
                    miTelefono.activarDesactivarWifi(activarWifi);
                    break;

                case 3:
                    System.out.print("¿Activar Bluetooth? (sí/no): ");
                    String respBt = scanner.nextLine().trim().toLowerCase();
                    boolean activarBt = respBt.equals("sí") || respBt.equals("si") || respBt.equals("s");
                    miTelefono.activarDesactivarBluetooth(activarBt);
                    break;

                case 4:
                    miTelefono.toggleModoOscuro();
                    break;

                case 5:
                    System.out.print("Ingresa nivel de brillo (0-100): ");
                    int brillo = scanner.nextInt();
                    miTelefono.ajustarBrillo(brillo);
                    break;

                case 6:
                    miTelefono.tomarFoto();
                    break;

                case 0:
                    System.out.println("¡Saliendo... Apagando el celular!");
                    break;

                default:
                    System.out.println("Opción inválida. Intenta de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}