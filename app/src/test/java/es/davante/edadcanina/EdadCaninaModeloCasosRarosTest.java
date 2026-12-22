package es.davante.edadcanina.modelo;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Reto "Casos raros": se decide qué hace el modelo con entradas poco comunes.
 * Decisión: "05" y "+5" son válidos y valen 5; el resto sigue las reglas normales.
 */
public class EdadCaninaModeloCasosRarosTest {

    @Test
    public void cerosALaIzquierdaSonValidos() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("05");
        assertEquals(Validacion.OK, modelo.calcular());
        assertEquals(35, modelo.getEdadHumana());
    }

    @Test
    public void signoMasSeInterpretaComoPositivo() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("+5");
        assertEquals(Validacion.OK, modelo.calcular());
        assertEquals(35, modelo.getEdadHumana());
    }

    @Test
    public void dobleCeroEsCeroYEstaFueraDeRango() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("00");
        assertEquals(Validacion.FUERA_DE_RANGO, modelo.calcular());
    }

    @Test
    public void negativoEstaFueraDeRango() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("-4");
        assertEquals(Validacion.FUERA_DE_RANGO, modelo.calcular());
    }

    @Test
    public void decimalConComaNoEsEntero() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("3,5");
        assertEquals(Validacion.NO_NUMERO, modelo.calcular());
    }
}
