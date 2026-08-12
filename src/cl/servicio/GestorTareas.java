package cl.servicio;

import cl.modelo.Tarea;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


/**
 * GestorTareas
 * Permite administrar las acciones que el usuario puede realizar luego de seleccionar una opción en la CLI.
 * Estas son agregar tarea, elimitar tarea, cambiar el estado de la tarea de pendiente a completada,
 * visualizar la lista de todas las tareas ylos atributos de cada una y por último, buscar una tarea filtrándola por su ID asignado.
 */
public class GestorTareas {
    private final List<Tarea> Tareas = new ArrayList<>();
    private int valorId = 1;

    /**
     * agregarTarea
     * Metodo que permite agregar una tarea a la lista de tareas
     *
     * @return Hace validación de los atributos nombre y prioridad.
     * Si el nombre  de la tarea no es valido o la prioridad no está en el rango solicitado
     * devuelve null.
     * <p>
     * En caso contrario permite añadir una nueva tarea.
     */
    public Tarea agregarTarea(String nombre, int prioridad) {
        if (!nombreValido(nombre) || !prioridadValida(prioridad)) {
            return null;
        }
        Tarea nuevaTarea = new Tarea(valorId, nombre.trim(), prioridad);
        Tareas.add(nuevaTarea);
        valorId++;
        return nuevaTarea;
    }

    /**
     * listarTareas
     * Crea una copia de la lista de todas las tareas (ArrayList<>(Tareas)) la devuelve.
     *
     * @return Devuelve una copia de todas las tareas.
     */
    public List<Tarea> listarTodas() {
        return Collections.unmodifiableList(new ArrayList<>(Tareas));
    }

    /**
     * listarPendientes
     * Crea una lista.
     *
     * @return Devuelve una lista con las tareas pendientes.
     */
    public List<Tarea> listarPendientes() {
        List<Tarea> listaTareasPendientes = new ArrayList<>(); //resultado
        for (Tarea Tarea : Tareas) {
            if (!Tarea.estaCompletada()) {
                listaTareasPendientes.add(Tarea);
            }
        }
        return listaTareasPendientes;
    }

    /**
     * listarCompletados
     * @return Devuelve una lista con las tareas completadas.
     */
    public List<Tarea> listarCompletadas() { //listarAtendidos
        List<Tarea> listaTareasCompletadas = new ArrayList<>(); //resultado
        for (Tarea Tarea : Tareas) {
            if (Tarea.estaCompletada()) {
                listaTareasCompletadas.add(Tarea);
            }
        }
        return listaTareasCompletadas;
    }

    /**
     * tareaCompletada
     * Busca una tarea por su ID. Si la encuentra valida si es que fue completada o no.
     * @return Si la tarea encontrada no fue completada devuelve false
     * Si la tarea encontrada sí fue completada devuelve true
     */
    public boolean marcarComoCompletada(int id) { // marcarComoAtendido
        Tarea TareaCompletada = buscarTareaId(id);
        if (TareaCompletada == null) {
            return false;
        }
        TareaCompletada.marcarComoCompletada();
        return true;
    }

    /**
     * eliminarTarea
     * Busca una tarea por su ID. Si la encuentra la elimina.
     * @return Si no encuentra la tarea devuelve falso.
     * Si sí encuentra la tarea, la elimina.
     *
     */
    public boolean eliminarTarea(int id) {
        Tarea TareaEliminada = buscarTareaId(id);
        if (TareaEliminada == null) {
            return false;
        }
        return Tareas.remove(TareaEliminada);
    }

    /**
     * buscarTareaId
     * Busca un tarea por su ID.
     * @return Si encuentra la tarea la devuelve.
     * Si no encuentra la tarea devuelve null.
     */
    public Tarea buscarTareaId(int id) {
        for (Tarea TareaEncontrada : Tareas) {
            if (TareaEncontrada.getId() == id) {
                return TareaEncontrada;
            }
        }
        return null;
    }

    /**
     * nombreValido
     * Valida que el nombre sea bajo las condiciones que se especifica
     * en el enunciado para el usuario.
     * @return Si el nombre sí es válido (no es nulo ni tiene espacios entre medio) devuelve true.
     */
    public boolean nombreValido(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }

    /**
     * prioridadValida
     * Valida que la prioridad se encuentre en el rango que se especifica al usuario en el enunciado.
     * @return Si la prioridad es 1 o 2 devuelve true.
     */
    public boolean prioridadValida(int prioridad) {
        return prioridad == 1 || prioridad == 2;
    }
}
