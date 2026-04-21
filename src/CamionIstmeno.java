public class CamionIstmeno {
    public int numeroUnidad;
    public int capacidad;
    public int totalPasajeros;
    public double ingresosTotales;
    public int contadorFolio;
    public int pasajerosTehuantepec;
    public int pasajerosSalinaCruz;
    public double precioTehuantepec;
    public double precioSalinaCruz;

    public CamionIstmeno(int numeroUnidad, int capacidad) {
        this.numeroUnidad = numeroUnidad;
        this.capacidad = capacidad;
        this.totalPasajeros = 0;
        this.ingresosTotales = 0.0;
        this.contadorFolio = 1000;
        this.pasajerosTehuantepec = 0;
        this.pasajerosSalinaCruz = 0;
    }

    public void abordar(Pasajero p) {
        // Validación del Reto Adicional: Capacidad
        if (totalPasajeros >= capacidad) {
            System.out.println("Capacidad llena. No puede abordar: " + p.nombre);
            return;
        }

        double precio = 0;
        if (p.destino.equalsIgnoreCase("Tehuantepec")) {
            precio = precioTehuantepec;
            pasajerosTehuantepec++;
        } else if (p.destino.equalsIgnoreCase("Salina Cruz")) {
            precio = precioSalinaCruz;
            pasajerosSalinaCruz++;
        } else {
            System.out.println("Destino no válido para: " + p.nombre);
            return;
        }

        // Regla del sistema: Costo mínimo $10
        if (precio < 10) precio = 10;

        System.out.println("Abordó: " + p.nombre + " | Folio: " + contadorFolio);
        this.totalPasajeros++;
        this.contadorFolio++;
        this.ingresosTotales += precio;
    }

    public void abordar(String nombre, String destino) {
        abordar(new Pasajero(nombre, destino));
    }

    public double calcularIngresos() {
        return ingresosTotales;
    }

    public void mostrarResumen() {
        System.out.println("\n=== RESUMEN UNIDAD " + numeroUnidad + " ===");
        System.out.println("Pasajeros Totales: " + totalPasajeros);
        System.out.println("Tehuantepec: " + pasajerosTehuantepec);
        System.out.println("Salina Cruz: " + pasajerosSalinaCruz);
        System.out.println("Ingresos: $" + ingresosTotales);
    }
}