
import java.util.Scanner;
import java.util.Locale;

/**
 * Problema 1 del proyecto integrador SimuVector-TIC.
 * Propósito: realizar cálculos geométricos y vectoriales
 * a partir de dos puntos del plano cartesiano.
 * Entradas: coordenadas X y Y de dos puntos.
 * Salidas: incremento en X, incremento en Y y magnitud del vector.
 */
public class problema1 {

    static Scanner leer = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        double x1, y1, x2, y2;
        double deltaX, deltaY, magnitud;

        System.out.println("\n================================");
        System.out.println("       SIMUVECTOR-TIC");
        System.out.println(" MODULO GEOMETRICO-VECTORIAL");
        System.out.println("================================");

        System.out.print("Ingresa X del punto 1: ");
        x1 = leer.nextDouble();

        System.out.print("Ingresa Y del punto 1: ");
        y1 = leer.nextDouble();

        System.out.print("Ingresa X del punto 2: ");
        x2 = leer.nextDouble();

        System.out.print("Ingresa Y del punto 2: ");
        y2 = leer.nextDouble();

        // Calcular incrementos
        deltaX = x2 - x1;
        deltaY = y2 - y1;

        // Calcular magnitud del vector
        magnitud = Math.sqrt(
            Math.pow(deltaX, 2) + Math.pow(deltaY, 2)
        );

        // Mostrar resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Incremento en X: " + deltaX);
        System.out.println("Incremento en Y: " + deltaY);
        System.out.println("Magnitud del vector: " + magnitud);

        leer.close();
    }
}