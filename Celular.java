package Trabajo;

import java.util.ArrayList;
import java.util.List;

public class Celular {
    protected String marca;
    protected String modelo;

    private  Bateria bateria;
    private List<App> apps = new ArrayList<>();
    private final String ID_UNICO;

    // Nuevos atributos de configuration (estados)
    private boolean wifiActivado = false;
    private boolean bluetoothActivado = false;
    private boolean modoOscuro = false;
    private int brilloPantalla = 50;  // 0 a 100

    public Celular(String marca, String modelo, int capacidadBateria, String idUnico) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = new Bateria(capacidadBateria);
        this.ID_UNICO = idUnico;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Bateria getBateria() {
        return bateria;
    }

    public void setBateria(Bateria bateria) {
        this.bateria = bateria;
    }

    public List<App> getApps() {
        return apps;
    }

    public void setApps(List<App> apps) {
        this.apps = apps;
    }

    public String getID_UNICO() {
        return ID_UNICO;
    }

    public boolean isWifiActivado() {
        return wifiActivado;
    }

    public void setWifiActivado(boolean wifiActivado) {
        this.wifiActivado = wifiActivado;
    }

    public boolean isBluetoothActivado() {
        return bluetoothActivado;
    }

    public void setBluetoothActivado(boolean bluetoothActivado) {
        this.bluetoothActivado = bluetoothActivado;
    }

    public boolean isModoOscuro() {
        return modoOscuro;
    }

    public void setModoOscuro(boolean modoOscuro) {
        this.modoOscuro = modoOscuro;
    }

    public int getBrilloPantalla() {
        return brilloPantalla;
    }

    public void setBrilloPantalla(int brilloPantalla) {
        this.brilloPantalla = brilloPantalla;
    }

    public final String getIdUnico() {
        return ID_UNICO;
    }

    public void encender() {
        System.out.println("Encendiendo " + marca + " " + modelo);
    }

    public void instalarApp(App app) {
        apps.add(app);
        System.out.println("App instalada: " + app.getNombre());
    }

    public void mostrarBateria() {
        System.out.println("Nivel de batería: " + bateria.getNivel() + "% - Voltaje: " + bateria.getVoltaje() + "V");
    }

    // Métodos de configuración con if-else

    public void activarDesactivarWifi(boolean activar) {
        if (activar) {
            if (!wifiActivado) {
                wifiActivado = true;
                System.out.println("WiFi activado exitosamente.");
            } else {
                System.out.println("El WiFi ya está activado.");
            }
        } else {
            if (wifiActivado) {
                wifiActivado = false;
                System.out.println("WiFi desactivado.");
            } else {
                System.out.println("El WiFi ya está desactivado.");
            }
        }
    }

    public void activarDesactivarBluetooth(boolean activar) {
        if (activar == bluetoothActivado) {
            System.out.println("Bluetooth ya está en ese estado.");
        } else {
            bluetoothActivado = activar;
            System.out.println("Bluetooth " + (activar ? "activado" : "desactivado") + ".");
        }
    }

    public void toggleModoOscuro() {
        modoOscuro = !modoOscuro;
        System.out.println("Modo oscuro ahora está: " + (modoOscuro ? "ACTIVADO" : "DESACTIVADO"));
    }

    public void ajustarBrillo(int nuevoBrillo) {
        if (nuevoBrillo >= 0 && nuevoBrillo <= 100) {
            brilloPantalla = nuevoBrillo;
            System.out.println("Brillo ajustado a: " + brilloPantalla + "%");
        } else {
            System.out.println("Error: El brillo debe estar entre 0 y 100.");
        }
    }

    // Método para mostrar estado actual de configuraciones
    public void mostrarConfiguraciones() {
        System.out.println("-------------------------------");
        System.out.println("\n--- Configuraciones actuales ---");
        System.out.println("WiFi:          " + (wifiActivado ? "Activado" : "Desactivado"));
        System.out.println("Bluetooth:     " + (bluetoothActivado ? "Activado" : "Desactivado"));
        System.out.println("Modo Oscuro:   " + (modoOscuro ? "Activado" : "Desactivado"));
        System.out.println("Brillo pantalla: " + brilloPantalla + "%");
        System.out.println("-------------------------------\n");
    }
}

