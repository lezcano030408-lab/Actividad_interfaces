// Moto.java
public class Moto implements Alquilable {
    private String cilindrada;
    private double precioBasePorDia;

    public Moto(String cilindrada, double precioBasePorDia) {
        this.cilindrada = cilindrada;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquier(int dias) {
        double precioTotal = precioBasePorDia * dias;
        if (dias > 5) {
            precioTotal *= 0.90; // 10% de descuento
        }
        return precioTotal;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Vehículo: Moto | Cilindrada: " + cilindrada + " | Precio por día: $" + precioBasePorDia);
    }
}