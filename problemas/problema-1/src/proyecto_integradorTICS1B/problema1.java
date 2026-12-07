package proyecto_integradorTICS1B;
import java.util.Scanner;

public class problema1 {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("=====================================================");
        System.out.println("        MODULO FINANCIERO - ITSOEH");
        System.out.println("=====================================================");

        double precioBase = leerNumero(s, "Monto del equipo (MXN): $");

        if (precioBase <= 0) {
            System.out.println("Error: El monto debe ser mayor a cero.");
            s.close();
            return;
        }

        System.out.println("\n--- VALIDACION DE CONDICIONES ---");

        boolean p = leerCondicion(s,
                "Cuenta con credencial de estudiante activa? (1 = Si / 0 = No): ");

        boolean q = leerCondicion(s,
                "El producto pertenece a la linea educativa? (1 = Si / 0 = No): ");

        double porcentajeImpuesto;
        String politicaFiscal;

        if (p && q) {
            porcentajeImpuesto = 0.00;
            politicaFiscal = "Tasa Cero (0%)";

        } else if (p ^ q) {
            porcentajeImpuesto = 0.08;
            politicaFiscal = "Tarifa Preferencial (8%)";

        } else {
            porcentajeImpuesto = 0.16;
            politicaFiscal = "Tarifa General (16%)";
        }

        double montoImpuesto = precioBase * porcentajeImpuesto;
        double totalPagar = precioBase + montoImpuesto;

        System.out.println("\n=====================================================");
        System.out.println("             DESGLOSE DE FACTURACION");
        System.out.println("=====================================================");

        System.out.printf("Subtotal Base  : $%.2f%n", precioBase);
        System.out.println("Estudiante (p) : " + (p ? "Acreditado" : "No acreditado"));
        System.out.println("Catalogo (q)   : " + (q ? "Educativo" : "Comercial"));
        System.out.println("Esquema Fiscal : " + politicaFiscal);
        System.out.printf("Impuesto (IVA) : $%.2f%n", montoImpuesto);
        System.out.printf("TOTAL A PAGAR  : $%.2f%n", totalPagar);

        System.out.println("=====================================================");

        s.close();
    }

    private static double leerNumero(Scanner scanner, String mensaje) {

        double numero;

        while (true) {

            System.out.print(mensaje);

            if (scanner.hasNextDouble()) {
                numero = scanner.nextDouble();
                return numero;
            } else {
                System.out.println("Error: Escriba un numero valido.");
                scanner.next();
            }
        }
    }

    private static boolean leerCondicion(Scanner scanner, String mensaje) {

        int valor;

        while (true) {

            System.out.print(mensaje);

            if (scanner.hasNextInt()) {
                valor = scanner.nextInt();

                if (valor == 0 || valor == 1) {
                    return valor == 1;
                } else {
                    System.out.println("Error: Solo puede escribir 1 o 0.");
                }

            } else {
                System.out.println("Error: Escriba 1 o 0.");
                scanner.next();
            }
        }
    }
}