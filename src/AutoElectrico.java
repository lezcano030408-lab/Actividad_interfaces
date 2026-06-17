public class AutoElectrico implements Alquilable, Cargable {
    private String modelo;
    private double precioBasePorDia;

    public AutoElectrico(String modelo, double precioBasePorDia) {
        this.modelo = modelo;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquier(int dias) {
        return (precioBasePorDia * dias) + 20.00;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Vehículo: Auto Eléctrico | Modelo: " + modelo + " | Precio por día: $" + precioBasePorDia + " (+ $20.00 mantenimiento de batería)");
    }

    @Override
    public void cargarBateria() {
        System.out.println("¡Cargando la batería del " + modelo + "! Conectado a la estación de carga rápida.");
    }
}