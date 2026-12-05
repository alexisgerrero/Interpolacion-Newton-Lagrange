package interpolacion;

public class Main {

    public static void main(String[] args) {
        // Nodos de prueba: f(x) = ln(x)
        double[] x = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] y = new double[x.length];
        for (int i = 0; i < x.length; i++) {
            y[i] = Math.log(x[i]);
        }
        double xEval = 2.5;
        double real = Math.log(xEval);

        System.out.println("=== PRUEBA 1: 5 nodos, f(x) = ln(x), evaluar en x = " + xEval + " ===");
        System.out.println("\n--- Tabla de diferencias divididas (Newton) ---");
        double newton = InterpolacionNewton.interpolacionNewton(x, y, xEval, true);
        double lagrange = InterpolacionLagrange.interpolacionLagrange(x, y, xEval);

        System.out.println();
        System.out.printf("Lagrange : %.12f%n", lagrange);
        System.out.printf("Newton   : %.12f%n", newton);
        System.out.printf("|L - N|  : %.3e%n", Math.abs(lagrange - newton));
        System.out.printf("Valor real ln(%.1f): %.12f%n", xEval, real);
        System.out.printf("Error absoluto (Lagrange): %.3e%n", Math.abs(lagrange - real));
        System.out.printf("Error absoluto (Newton)  : %.3e%n", Math.abs(newton - real));

        // Prueba 2: agregar un nuevo nodo x = 6
        double[] x2 = {1.0, 2.0, 3.0, 4.0, 5.0, 6.0};
        double[] y2 = new double[x2.length];
        for (int i = 0; i < x2.length; i++) {
            y2[i] = Math.log(x2[i]);
        }
        System.out.println("\n=== PRUEBA 2: se agrega el nodo x = 6 ===");
        System.out.println("\n--- Tabla de diferencias divididas (Newton) ---");
        double newton2 = InterpolacionNewton.interpolacionNewton(x2, y2, xEval, true);
        double lagrange2 = InterpolacionLagrange.interpolacionLagrange(x2, y2, xEval);
        System.out.println();
        System.out.printf("Lagrange : %.12f%n", lagrange2);
        System.out.printf("Newton   : %.12f%n", newton2);
        System.out.printf("|L - N|  : %.3e%n", Math.abs(lagrange2 - newton2));
        System.out.printf("Error absoluto (Newton)  : %.3e%n", Math.abs(newton2 - real));
    }
}
