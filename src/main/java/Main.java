import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        ServicioTipoCambio service = new ServicioTipoCambio();
        ConversorDeDivisas converter = new ConversorDeDivisas();

        while (true) {
            System.out.println("=== Conversor de Monedas ===");
            System.out.println("1. USD → ARS");
            System.out.println("2. ARS → USD");
            System.out.println("3. USD → BRL");
            System.out.println("4. BRL → USD");
            System.out.println("5. USD → COP");
            System.out.println("6. COP → USD");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            int opcion = sc.nextInt();

            if (opcion == 7) {
                System.out.println("Saliendo... ¡Gracias por usar el conversor!");
                break;
            }

            System.out.print("Ingresa el monto: ");
            double monto = sc.nextDouble();

            String from = "";
            String to = "";

            switch (opcion) {
                case 1:
                    from = "USD";
                    to = "ARS";
                    break;
                case 2:
                    from = "ARS";
                    to = "USD";
                    break;
                case 3:
                    from = "USD";
                    to = "BRL";
                    break;
                case 4:
                    from = "BRL";
                    to = "USD";
                    break;
                case 5:
                    from = "USD";
                    to = "COP";
                    break;
                case 6:
                    from = "COP";
                    to = "USD";
                    break;
                default:
                    System.out.println("Opción inválida.");
                    continue;
            }


            ApiRespuesta data = service.getRates(from);
            double rate = data.conversion_rates.get(to);
            double resultado = converter.convert(monto, rate);

            System.out.printf("%.2f %s = %.2f %s%n", monto, from, resultado, to);
        }
    }
}
