package proyecto_integradorTICS1B;
import java.util.Scanner;
public class Modulo2_geometrico {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("\n=====================================================");
        System.out.println("        MODULO GEOMETRICO - ITSOEH                   ");
        System.out.println("=====================================================");

        // Lectura de coordenadas
        double x1 = leerNumero(s, ">> Ingrese X1 (Punto 1): ");
        double y1 = leerNumero(s, ">> Ingrese Y1 (Punto 1): ");

        double x2 = leerNumero(s, ">> Ingrese X2 (Punto 2): ");
        double y2 = leerNumero(s, ">> Ingrese Y2 (Punto 2): ");

        // Calculo de incrementos
        double deltaX = x2 - x1;
        double deltaY = y2 - y1;

        // Calculo de distancia
        double distancia = Math.sqrt(
                Math.pow(deltaX, 2) + Math.pow(deltaY, 2));

        // Mostrar resultados
        System.out.println("\n+---------------------------------------------------+");
        System.out.println("|               RESULTADOS VECTORIALES              |");
        System.out.println("+---------------------------------------------------+");
        System.out.printf("  * Coordenada P1 : (%.2f, %.2f)\n", x1, y1);
        System.out.printf("  * Coordenada P2 : (%.2f, %.2f)\n", x2, y2);
        System.out.printf("  * Delta X (dx)  : %.2f\n", deltaX);
        System.out.printf("  * Delta Y (dy)  : %.2f\n", deltaY);
        System.out.printf("  * Distancia (d) : %.4f u\n", distancia);
        System.out.println("+---------------------------------------------------+");
        s.close();
    }

    // Metodo para leer y validar numeros decimales
    private static double leerNumero(Scanner scanner, String mensaje) {

        System.out.print(mensaje);

        while (!scanner.hasNextDouble()) {
            System.out.println("[!] Entrada no valida. Escriba un numero.");
            scanner.next();
            System.out.print(mensaje);
        }
        return scanner.nextDouble();
    }
}
