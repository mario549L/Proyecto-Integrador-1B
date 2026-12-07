
import java.util.Scanner;

public class problema2 {

    static Scanner leer = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       SIMUVECTOR-TIC");
        System.out.println("     MODULO FINANCIERO-LOGICO");
        System.out.println("====================================");

        moduloFinanciero();
    }

    public static void moduloFinanciero() {

        double costo;
        boolean p, q;
        double porcentaje;
        double impuesto;
        double total;

        System.out.print("Ingresa el costo del equipo tecnologico: $");
        costo = leer.nextDouble();

        System.out.print("¿El comprador es estudiante acreditado? (true/false): ");
        p = leer.nextBoolean();

        System.out.print("¿El equipo pertenece al catalogo educativo? (true/false): ");
        q = leer.nextBoolean();

        // Evaluacion de las condiciones logicas
        if (p && q) {
            porcentaje = 0.00;
        } else if (p || q) {
            porcentaje = 0.08;
        } else {
            porcentaje = 0.16;
        }

        // Calculo del impuesto y total
        impuesto = costo * porcentaje;
        total = costo + impuesto;

        // Mostrar resultados
        System.out.println("\n========== RESULTADOS ==========");
        System.out.printf("Costo del equipo: $%.2f%n", costo);
        System.out.printf("Porcentaje de impuesto: %.0f%%%n", porcentaje * 100);
        System.out.printf("Monto del impuesto: $%.2f%n", impuesto);
        System.out.printf("Total a pagar: $%.2f%n", total);
        System.out.println("================================");
    }
}