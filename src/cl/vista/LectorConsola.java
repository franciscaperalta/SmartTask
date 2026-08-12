package cl.vista;

import java.util.Scanner;

/** Toma la información ingresada por consola. */
public class LectorConsola {
    private final Scanner scanner;

    public LectorConsola(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Lee un número entero y si es que no es de ese tipo arroja un error y un mensaje hasta que se ingrese
     * un valor válido*/
    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine();
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException error) {
                System.out.println("Debe ingresar un número entero.");
            }
        }
    }

    /** Lee cadena de caracteres. Si el campo está vacío o solo con espacios arroja un mensaje de advertencia
     * y lo muestra hasta que se ingrese un texto válido */
    public String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Ingrese texto por favor.");
        }
    }
}
