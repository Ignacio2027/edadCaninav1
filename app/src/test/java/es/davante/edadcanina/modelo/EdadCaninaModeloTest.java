package es.davante.edadcanina.modelo;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Pruebas del modelo. Se ejecutan en el ordenador, sin emulador,
 * porque el modelo no depende de Android.
 */
public class EdadCaninaModeloTest {

    @Test
    public void inicialmenteNoHayNadaCalculado() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        assertEquals(Validacion.SIN_CALCULAR, modelo.getValidacion());
    }

    @Test
    public void seis_da42() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("6");
        assertEquals(Validacion.OK, modelo.calcular());
        assertEquals(42, modelo.getEdadHumana());
    }

    @Test
    public void losEspaciosSeIgnoran() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("  6 ");
        assertEquals(Validacion.OK, modelo.calcular());
        assertEquals(42, modelo.getEdadHumana());
    }

    @Test
    public void textoVacioEsError() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("");
        assertEquals(Validacion.VACIO, modelo.calcular());
    }

    @Test
    public void soloEspaciosEsVacio() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("   ");
        assertEquals(Validacion.VACIO, modelo.calcular());
    }

    @Test
    public void letrasNoSonNumero() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("abc");
        assertEquals(Validacion.NO_NUMERO, modelo.calcular());
    }

    @Test
    public void decimalesNoSonNumeroEntero() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("3.5");
        assertEquals(Validacion.NO_NUMERO, modelo.calcular());
    }

    @Test
    public void ceroEstaFueraDeRango() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("0");
        assertEquals(Validacion.FUERA_DE_RANGO, modelo.calcular());
    }

    @Test
    public void treintaYUnoEstaFueraDeRango() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("31");
        assertEquals(Validacion.FUERA_DE_RANGO, modelo.calcular());
    }

    @Test
    public void losLimitesSonValidos() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("1");
        assertEquals(Validacion.OK, modelo.calcular());
        assertEquals(7, modelo.getEdadHumana());

        modelo.setEdadTexto("30");
        assertEquals(Validacion.OK, modelo.calcular());
        assertEquals(210, modelo.getEdadHumana());
    }

    @Test
    public void siCambiaElTextoElResultadoCaduca() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("6");
        modelo.calcular();

        modelo.setEdadTexto("7");

        assertEquals(Validacion.SIN_CALCULAR, modelo.getValidacion());
        assertEquals(0, modelo.getEdadHumana());
    }

    @Test
    public void siElTextoEsElMismoElResultadoSeMantiene() {
        EdadCaninaModelo modelo = new EdadCaninaModelo();
        modelo.setEdadTexto("6");
        modelo.calcular();

        modelo.setEdadTexto("6");

        assertEquals(Validacion.OK, modelo.getValidacion());
        assertEquals(42, modelo.getEdadHumana());
    }
}