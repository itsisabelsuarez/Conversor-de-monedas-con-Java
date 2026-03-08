import java.util.Scanner;

public class Menu {

    ApiService api = new ApiService();
    Conversor conversor = new Conversor();

    public void mostrarMenu() {

        Scanner lectura = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 7) {

            System.out.println("""
                    *******************************
                    Sea bienvenido al conversor
                    1) USD -> ARS
                    2) ARS -> USD
                    3) USD -> BRL
                    4) BRL -> USD
                    5) USD -> COP
                    6) COP -> USD
                    7) Salir
                    *******************************
                    """);

            opcion = lectura.nextInt();

            if (opcion != 7) {

                System.out.println("Ingrese el valor que desea convertir:");
                double valor = lectura.nextDouble();

                try {

                    MonedaRespuesta datos = api.obtenerDatos();
                    double tasa = 0;
                    String monedaDestino = "";

                    switch (opcion) {

                        case 1:
                            tasa = datos.conversion_rates.get("ARS");
                            monedaDestino = "ARS";
                            break;

                        case 2:
                            tasa = 1 / datos.conversion_rates.get("ARS");
                            monedaDestino = "USD";
                            break;

                        case 3:
                            tasa = datos.conversion_rates.get("BRL");
                            monedaDestino = "BRL";
                            break;

                        case 4:
                            tasa = 1 / datos.conversion_rates.get("BRL");
                            monedaDestino = "USD";
                            break;

                        case 5:
                            tasa = datos.conversion_rates.get("COP");
                            monedaDestino = "COP";
                            break;

                        case 6:
                            tasa = 1 / datos.conversion_rates.get("COP");
                            monedaDestino = "USD";
                            break;

                        default:
                            System.out.println("Opción inválida");
                            break;
                    }

                    double resultado = conversor.convertir(valor, tasa);

                    System.out.println("Resultado: " + resultado + " " + monedaDestino);

                } catch (Exception e) {
                    System.out.println("Error al obtener datos de la API");
                }

            }
        }

        System.out.println("Programa finalizado.");
    }
}
