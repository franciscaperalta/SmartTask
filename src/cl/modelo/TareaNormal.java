package cl.modelo;


/**
 * TareaNormal
 * Es una clase que representa una tarea con una prioridad normal.
 * ES una clase hija de Tarea, por lo que hereda su atributos.
 *
 */
public class TareaNormal extends Tarea {

    public TareaNormal(int id, String nombre) {
        super(id, nombre, 1);
    }


}
