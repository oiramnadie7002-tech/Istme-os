public class ConstructorIstmo {
    public static void main(String[] args) {
        // Crear la unidad con los datos del PDF
        CamionIstmeno miCamion = new CamionIstmeno(101, 10);
        
        // Configurar precios base
        miCamion.precioTehuantepec = 50;
        miCamion.precioSalinaCruz = 80;

        // Ejecutar pruebas de abordaje (Parte 9 del PDF)
        miCamion.abordar("Ana", "Tehuantepec");
        miCamion.abordar("Luis", "Tehuantepec");
        miCamion.abordar("Carlos", "Tehuantepec");
        miCamion.abordar("Marta", "Tehuantepec");
        miCamion.abordar("Pedro", "Tehuantepec");
        
        miCamion.abordar("Sofia", "Salina Cruz");
        miCamion.abordar("Juan", "Salina Cruz");
        miCamion.abordar("Elena", "Salina Cruz");
        miCamion.abordar("Diego", "Salina Cruz");
        miCamion.abordar("Laura", "Salina Cruz");

        // Resultado final
        miCamion.mostrarResumen();
    }
}

//MatusMedinaMarioEidan
//CastroVillalobosElvisDaniel
//RicardezPerezAssiriaAstrid
//PinzónGranellTonaliGilbeerto