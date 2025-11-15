package serive;

import java.util.ArrayList;
import java.util.List;

import domain.Vehiculo;
import domain.EspacioParqueadero;

public class GestionParqueadero {

    private List<Vehiculo> vehiculosRegistrados;
    private List<EspacioParqueadero> espacios;

    public GestionParqueadero() {
        vehiculosRegistrados = new ArrayList<>();
        espacios = new ArrayList<>();
    }

    public void registrarVehiculo(Vehiculo vehiculo) {
        vehiculosRegistrados.add(vehiculo);
        System.out.println("Vehículo registrado: " + vehiculo.getPlaca());
    }

    public void agregarEspacio(EspacioParqueadero espacio) {
        espacios.add(espacio);
        System.out.println("Espacio agregado: Nº " + espacio.getNumero() + " (" + espacio.getTipoPermitido() + ")");
    }

    public void mostrarEspaciosDisponibles() {
        System.out.println("\nEspacios disponibles:");
        for (EspacioParqueadero e : espacios) {
            if (!e.isOcupado()) {
                System.out.println("- Espacio " + e.getNumero() + " (" + e.getTipoPermitido() + ")");
            }
        }
    }

    public void asignarEspacio(String placaVehiculo, int numeroEspacio) {

        Vehiculo vehiculo = null;
        for (Vehiculo v : vehiculosRegistrados) {
            if (v.getPlaca().equals(placaVehiculo)) {
                vehiculo = v;
                break;
            }
        }

        if (vehiculo == null) {
            System.out.println("Error: Vehículo con placa " + placaVehiculo + " no registrado.");
            return;
        }

        EspacioParqueadero espacio = null;
        for (EspacioParqueadero e : espacios) {
            if (e.getNumero() == numeroEspacio) {
                espacio = e;
                break;
            }
        }

        if (espacio == null) {
            System.out.println("Error: Espacio " + numeroEspacio + " no existe.");
            return;
        }

        try {
            espacio.asignarVehiculo(vehiculo);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
