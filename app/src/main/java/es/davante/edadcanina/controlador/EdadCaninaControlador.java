package es.davante.edadcanina.controlador;

import es.davante.edadcanina.modelo.EdadCaninaModelo;

/**
 * Recibe las acciones del usuario y le da órdenes al modelo. Nada más.
 * No tiene referencias a vistas: no sabe que existen botones ni campos,
 * por eso se puede probar sin emulador.
 */
public class EdadCaninaControlador {

    private final EdadCaninaModelo modelo;

    // El modelo llega por el constructor para que el controlador no lo cree
    // él mismo: así en las pruebas se le puede pasar uno cualquiera.
    public EdadCaninaControlador(EdadCaninaModelo modelo) {
        this.modelo = modelo;
    }

    // Acción del botón Calcular.
    public void calcular() {
        modelo.calcular();
    }

    // Acción del botón Limpiar.
    public void limpiar() {
        modelo.limpiar();
    }
}