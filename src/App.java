public class App {
    public static void main(String[] args) {
       
        Alquilable[] inventario = {
            new Auto("Toyota Corolla", 50.0),
            new Moto("Yamaha 300cc", 30.0),
            new AutoElectrico("Tesla Model 3", 80.0) 
        };

        System.out.println("--- COTIZACIONES DE ALQUILER (7 DIAS) ---");
        for (Alquilable vehiculo : inventario) {
            vehiculo.mostrarDetalles();
            double precio = vehiculo.calcularPrecioAlquier(7);
            System.out.println("Precio total por 7 días: $" + precio);
            System.out.println("----------------------------------------");
        }

        
        System.out.println("\n--- ZONA DE RECARGA ---");
        Alquilable vehiculoMisterioso = inventario[2]; 

        if (vehiculoMisterioso instanceof Cargable) {
            Cargable cocheEnchufable = (Cargable) vehiculoMisterioso;
            cocheEnchufable.cargarBateria();
        }
    }
}