package es.davante.edadcanina.controlador;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import es.davante.edadcanina.modelo.EdadCaninaModelo;
import es.davante.edadcanina.modelo.Validacion;

/**
 * Se simulan los clics llamando a los métodos del controlador
 * y se comprueba el modelo. No hace falta emulador.
 */
public class EdadCaninaControladorTest {

    private EdadCaninaModelo modelo;
    private EdadCaninaControlador controlador;

    @Before
    public void preparar() {
        modelo = new EdadCaninaModelo();
        controlador = new EdadCaninaControlador(modelo);
    }

    @Test
    public void calcularPideAlModeloQueCalcule() {
        modelo.setEdadTexto("6");

        controlador.calcular();

        assertEquals(Validacion.OK, modelo.getValidacion());
        assertEquals(42, modelo.getEdadHumana());
    }

    @Test
    public void calcularConElCampoVacioDejaElErrorEnElModelo() {
        controlador.calcular();

        assertEquals(Validacion.VACIO, modelo.getValidacion());
    }

    @Test
    public void limpiarBorraTextoYResultado() {
        modelo.setEdadTexto("6");
        controlador.calcular();

        controlador.limpiar();

        assertEquals("", modelo.getEdadTexto());
        assertEquals(0, modelo.getEdadHumana());
        assertEquals(Validacion.SIN_CALCULAR, modelo.getValidacion());
    }

    @Test
    public void limpiarQuitaElErrorAunqueElTextoYaEstuvieraVacio() {
        controlador.calcular(); // campo vacío: queda el error VACIO

        controlador.limpiar();

        assertEquals(Validacion.SIN_CALCULAR, modelo.getValidacion());
    }
}