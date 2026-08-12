package cl.modelo;

import cl.contrato.Accionable;

/**
 * Clase Tarea:
 * Corresponde a una tarea que puede haber sido realizada o no.
 * <p>En esta clase se encuentran los atributos de la tarea.
 * Estos son ID, nombre, prioridad y estado.</p>
 */

public class Tarea implements Accionable {
    private final int id;
    private String nombre;
    private int prioridad;
    private boolean completada;



    /**
     * Tarea Pendiente (o No Completada):
     * Es una tarea que aún no ha sido realizada.
     * @param id        Número único que identifica la tarea
     * @param nombre    Nombre o breve descripción de la tarea
     * @param prioridad Prioridad de la tarea: 1) Normal, 2) Urgente
     */
    public Tarea(int id, String nombre, int prioridad) {
        this.id = id;
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public int getId() {
        return id;
    }

    public String getNombre()
    { return nombre;
    }

    public int getPrioridad()
    { return prioridad;
    }

    public boolean estaCompletada() {
        return completada;
    }

    /**
     * El nombre es actualizado una vez que el gestor ejecuta la acción solicitada.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * La prioridad es actualizada una vez que el gestor ejecuta la acción solicitada.
     */
    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    /**
     * La tarea cambia su estado de "Pendiente" (o "No Realizada") a "Completada"
     */



    /**
     * @return Permite visualizar el id, el nombre, la prioridad y el estado de la tarea.
     */
    @Override
    public String toString() {
        return "ID: " + id
                + " | Nombre: " + nombre
                + " | Prioridad: " + estadoPrioridad()
                + " | Estado: " + (completada ? "Completada" : "Pendiente");
    }

    private String estadoPrioridad() {
        if (prioridad == 1)
            return "Normal";
        else
            return "Urgente";
    }


    @Override
    public void marcarComoCompletada() {
        this.completada = true;
    }


}
