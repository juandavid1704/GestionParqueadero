package app;

import domain.Vehiculo;
import domain.EspacioParqueadero;
import serive.GestionParqueadero;

public class main {
    public static void Main(String[] args) {

        GestionParqueadero sistema = new GestionParqueadero();

        // Registrar espacios
        sistema.agregarEspacio(new EspacioParqueadero(1, "carro"));
        sistema.agregarEspacio(new EspacioParqueadero(2, "moto"));
        sistema.agregarEspacio(new EspacioParqueadero(3, "carro"));

        // Vehículo del propietario Juan David (tu nombre)
        Vehiculo vehiculoJuan = new Vehiculo("ABC123", "carro", "Juan David");
        sistema.registrarVehiculo(vehiculoJuan);

        sistema.mostrarEspaciosDisponibles();

        // Asignar espacio 1 al vehículo
        sistema.asignarEspacio("ABC123", 1);

        sistema.mostrarEspaciosDisponibles();
    }
}
