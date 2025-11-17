
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        ConsultaApi apiConexion = new ConsultaApi();
        ValoresDeConversion tasasActuales = apiConexion.obtenerTasas("USD");

        int eleccionUsuario = 0;
        Scanner scanner = new Scanner(System.in);

        Conversor conversor = new Conversor(tasasActuales);

        String[][] opciones = {
                {"USD", "ARS", "dólares", "pesos argentinos"},
                {"ARS", "USD", "pesos argentinos", "dólares"},
                {"USD", "BRL", "dólares", "reales brasileños"},
                {"BRL", "USD", "reales brasileños", "dólares"},
                {"USD", "COP", "dólares", "pesos colombianos"},
                {"COP", "USD", "pesos colombianos", "dólares"}
        };

        while (eleccionUsuario != 7){
            System.out.printf("""
                ****************************************** 
                Sea bienvenido/a al conversor de monedas.
                
                1) Dolar => Peso argentino
                2) Peso argentino => Dolar
                3) Dolar => Real brasileño
                4) Real brasileño => Dolar
                5) Dolar => Peso colombiano
                6) Peso colombiano => Dolar
                7) Salir
                Elija una opcion valida:
                ******************************************
                """);

            eleccionUsuario = scanner.nextInt();

            if (eleccionUsuario >= 1 && eleccionUsuario <= 6) {

                String[] parametros = opciones[eleccionUsuario - 1];
                String monedaOrigen = parametros[0];
                String monedaDestino = parametros[1];
                String nombreOrigen = parametros[2];
                String nombreDestino = parametros[3];

                System.out.println("Ingresa el monto a convertir:");
                double monto = scanner.nextDouble();

                double resultado = conversor.convertir(monedaOrigen, monedaDestino, monto);
                String resultadoFormateado = String.format("%.2f", resultado);

                System.out.printf("%.2f %s son: %s %s.%n", monto, nombreOrigen, resultadoFormateado, nombreDestino);

            } else if (eleccionUsuario == 7) {
                System.out.println("Gracias por usar nuestra aplicación.");
            } else {
                System.out.println("Opción inválida, intenta nuevamente.");
            }
        }
        scanner.close();
    }
}

