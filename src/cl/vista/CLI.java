package cl.vista;

import cl.modelo.Tarea;
import cl.servicio.GestorTareas;
import cl.vista.LectorConsola;

import java.util.List;

public class CLI {

    private final GestorTareas gestor;
    private final LectorConsola lector;

    public CLI(GestorTareas gestor, LectorConsola lector) {
        this.gestor = gestor;
        this.lector = lector;
    }

    public void iniciarMenu() {

        int opcion;

        do {
            mostrarMenu();
            opcion = lector.leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    agregarTarea();
                    break;

                case 2:
                    eliminarTarea();
                    break;

                case 3:
                    completarTarea();
                    break;

                case 4:
                    mostrar(gestor.listarPendientes());
                    break;

                case 5:
                    mostrar(gestor.listarCompletadas());
                    break;


                case 6:
                    gestor.listarTodas();

                case 7:
                    System.out.println("\n¡Hasta luego!");
                    break;

                default:
                    System.out.println("\nOpción inválida. Por favor ingrese una opción válida.");
            }

        } while (opcion != 7);

    }

    private void mostrarMenu() {

        System.out.println();
        System.out.println("=================================");
        System.out.println("      Bienvenido a SmartTask");
        System.out.println("=================================");
        System.out.println("1) Agregar una tarea");
        System.out.println("2) Eliminar una tarea");
        System.out.println("3) Completar una tarea");
        System.out.println("4) Ver lista de tareas pendientes");
        System.out.println("5) Ver lista de tareas completadas");
        System.out.println("6) Ver lista de todas las tareas");
        System.out.println("67) Salir");
        System.out.println("=================================");
    }


    private void agregarTarea() {

        System.out.println("\n--- Agregar tarea ---");
        String nombre = lector.leerTexto("Nombre: ");
        int prioridad = lector.leerEntero("Prioridad (1 = Normal, 2 = Urgente): ");
        Tarea tareaIngresada = gestor.agregarTarea(nombre, prioridad);
        if (tareaIngresada == null) {
            System.out.println("No se pudo agregar la tarea. Verifique datos por favor");
        } else {
            System.out.println("Tarea agregada exitosamente. El ID de la tarea es " + tareaIngresada.getId() + ".");
        }


    }

    private void eliminarTarea() {

        System.out.println("\n--- Eliminar tarea ---");

        int id = lector.leerEntero("Ingresa el ID de la tarea a eliminar: ");
        System.out.println(gestor.eliminarTarea(id)
                ? "Tarea eliminada exitosamente."
                : "ID no existe.");
    }


    private void completarTarea() {
        int id = lector.leerEntero("ID que fue atendido: ");
        System.out.println(gestor.marcarComoCompletada(id)
                ? "Estado actualizado de la tarea: Completada"
                : "ID no existe");
    }


    private void mostrar(List<Tarea> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay datos para mostrar.");
            return;
        }
        for (Tarea michi : lista) {
            System.out.println(michi);
        }
    }


    private void mostrarTabla(List<Tarea> tareas) {

        if (tareas.isEmpty()) {
            System.out.println("No hay tareas.");
            return;
        }

        System.out.println();
        System.out.println("+------+------------------------------+------------+--------------+");
        System.out.printf(
                "| %-4s | %-28s | %-10s | %-12s |%n",
                "ID",
                "Nombre",
                "Prioridad",
                "Estado"
        );
        System.out.println("+------+------------------------------+------------+--------------+");

        for (Tarea tarea : tareas) {

            String prioridad;

            if (tarea.getPrioridad() == 1) {
                prioridad = "Normal";
            } else if (tarea.getPrioridad() == 2) {
                prioridad = "Urgente";
            } else {
                prioridad = "Desconocida";
            }

            String estado = tarea.estaCompletada()
                    ? "Completada"
                    : "Pendiente";

            System.out.printf(
                    "| %-4d | %-28s | %-10s | %-12s |%n",
                    tarea.getId(),
                    tarea.getNombre(),
                    prioridad,
                    estado
            );

        }

        System.out.println("+------+------------------------------+------------+--------------+");
    }
}

