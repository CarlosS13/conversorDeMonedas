import java.util.random.RandomGenerator;

public class Conversor {
    private final ValoresDeConversion tasasBase;

    public Conversor(ValoresDeConversion tasas){
        this.tasasBase = tasas;
    }

    public double convertir(String monedaOrigen, String monedaDestino, double monto) {

        double tasaOrigen = obtenerTasasPorNombre(monedaOrigen);
        double tasaDestino = obtenerTasasPorNombre(monedaDestino);

        if (monedaDestino.toUpperCase().equals("USD")) {
            return monto / tasaOrigen;
        }
        if (monedaOrigen.toUpperCase().equals("USD")) {
            return monto * tasaDestino;
        }
        String mensajeError = String.format("Conversion no soportada.");
        throw new IllegalArgumentException(mensajeError);
    }

    private double obtenerTasasPorNombre(String nombreMoneda){
        return switch (nombreMoneda.toUpperCase()) {
            case "USD" -> this.tasasBase.USD();
            case "ARS" -> this.tasasBase.ARS();
            case "BRL" -> this.tasasBase.BRL();
            case "COP" -> this.tasasBase.COP();
            default -> throw new IllegalArgumentException("Moneda no soportada: " + nombreMoneda);
        };
    }
}

