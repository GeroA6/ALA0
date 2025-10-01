import java.util.Scanner;

public class ValidadorInput {
    // Es static para no tener que crear una instancia de la clase cada vez que quiero usarlo 
    // Es final para que no se pueda reasignar
    private static final Scanner scanner = new Scanner(System.in);

    // Validar y capturar un String no vacío
    public static String leerStringValido(String mensaje) {
        String input;
        while (true) {
            System.out.print(mensaje);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Entrada inválida. Ingresá un texto no vacío.");
        }
    }

    // Validar y capturar un int dentro de un rango
    public static int leerIntValido(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine().trim();
            try {
                int valor = Integer.parseInt(input);
                if (valor < min || valor > max) {
                    System.out.println("El número debe estar entre " + min + " y " + max + ".");
                } else {
                    return valor;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingresá un número entero.");
            }
        }
    }

    // Validar y capturar un double dentro de un rango
    public static double leerDoubleValido(String mensaje, double min, double max) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine().trim();
            try {
                double valor = Double.parseDouble(input);
                if (valor < min || valor > max) {
                    System.out.println("El número debe estar entre " + min + " y " + max + ".");
                } else {
                    return valor;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingresá un número decimal (por ejemplo: 8.5).");
            }
        }
    }
}

