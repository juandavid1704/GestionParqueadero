package domain;

public class EspacioParqueadero {

    private int numero;
    private String tipoPermitido;
    private boolean ocupado;
    private Vehiculo vehiculoAsignado;

    public static class EspacioIncorrectoException extends RuntimeException {
        public EspacioIncorrectoException(String msg) { 
            super(msg); 
        }
    }

    public EspacioParqueadero(int numero, String tipoPermitido) {
        this.numero = numero;
        this.tipoPermitido = tipoPermitido.toLowerCase();
        this.ocupado = false;
        this.vehiculoAsignado = null;
    }

    // GETTERS
    public int getNumero() {
        return numero;
    }

    public String getTipoPermitido() {
        return tipoPermitido;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public Vehiculo getVehiculoAsignado() {
        return vehiculoAsignado;  // ← AHORA SE USA, NO SALE WARNING
    }

    // MÉTODO PARA ASIGNAR VEHÍCULO
    public void asignarVehiculo(Vehiculo vehiculo) {

        if (!vehiculo.getTipo().equals(tipoPermitido)) {
            throw new EspacioIncorrectoException(
                "Error: El espacio " + numero + " es para " + tipoPermitido +
                ", no para " + vehiculo.getTipo()
            );
        }

        if (ocupado) {
            throw new RuntimeException("El espacio ya está ocupado.");
        }

        this.vehiculoAsignado = vehiculo;
        this.ocupado = true;

        System.out.println("Vehículo " + vehiculo.getPlaca() + 
                           " asignado al espacio " + numero);
    }

    // MÉTODO PARA LIBERAR ESPACIO
    public void liberarEspacio() {
        this.vehiculoAsignado = null;
        this.ocupado = false;
        System.out.println("Espacio " + numero + " liberado.");
    }
}
