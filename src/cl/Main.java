package cl;

import cl.servicio.GestorTareas;
import cl.vista.CLI;
import cl.vista.LectorConsola;

import java.util.Scanner;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            GestorTareas gestor = new GestorTareas();
            LectorConsola lector = new LectorConsola(scanner);
            new CLI(gestor, lector).iniciarMenu();
        }
    }
}