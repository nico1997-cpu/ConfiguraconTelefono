package Trabajo;

public class Smartphone extends Celular {

    private String sistemaOperativo;

    public Smartphone(String marca, String modelo, int capacidadBateria, String idUnico, String sistemaOperativo) {
        super(marca, modelo, capacidadBateria, idUnico);
        this.sistemaOperativo = sistemaOperativo;
    }

    @Override
    public void encender() {
        super.encender();
        System.out.println("Sistema operativo: " + sistemaOperativo + " cargando...");
    }

    public void tomarFoto() {
        System.out.println("Tomando foto con " + super.marca + " " + super.modelo);
    }

    // Ejemplo: sobrescribe un método para darle un toque especial al smartphone
    @Override
    public void toggleModoOscuro() {
        super.toggleModoOscuro();
        boolean modoOscuro = false;
        if (modoOscuro) {  // accedemos porque es protected o vía getter si fuera private
            System.out.println("(Modo oscuro optimizado para AMOLED en smartphone)");
        }
    }
}
