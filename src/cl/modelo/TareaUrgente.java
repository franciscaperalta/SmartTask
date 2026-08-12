package cl.modelo;
/**
 * TareaUrgente
 * Es una clase que representa una tarea con una prioridad urgente.
 * ES una clase hija de Tarea, por lo que hereda su atributos.
 *
 */

public class TareaUrgente extends Tarea {

    public TareaUrgente(int id, String nombre) {
        super(id, nombre, 2);
    }

}