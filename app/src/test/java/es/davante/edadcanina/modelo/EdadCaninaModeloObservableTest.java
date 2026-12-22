package es.davante.edadcanina.modelo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import androidx.databinding.Observable;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import es.davante.edadcanina.BR;

/**
 * Comprueba que el modelo avisa de sus cambios (y que no avisa de más).
 */
public class EdadCaninaModeloObservableTest {

    private EdadCaninaModelo modelo;
    // Aquí se apuntan los avisos que recibe la "vista" de pruebas.
    private List<Integer> avisos;

    @Before
    public void preparar() {
        modelo = new EdadCaninaModelo();
        avisos = new ArrayList<>();
        modelo.addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() {
            @Override
            public void onPropertyChanged(Observable sender, int propertyId) {
                avisos.add(propertyId);
            }
        });
    }

    @Test
    public void calcularAvisaDelResultadoYDeLaValidacion() {
        modelo.setEdadTexto("6");
        avisos.clear();

        modelo.calcular();

        assertTrue(avisos.contains(BR.edadHumana));
        assertTrue(avisos.contains(BR.validacion));
    }

    @Test
    public void cambiarElTextoAvisaDelTexto() {
        modelo.setEdadTexto("6");

        assertTrue(avisos.contains(BR.edadTexto));
    }

    @Test
    public void escribirElMismoTextoNoAvisa() {
        modelo.setEdadTexto("6");
        avisos.clear();

        modelo.setEdadTexto("6");

        assertEquals(0, avisos.size());
    }

    @Test
    public void cambiarElTextoDespuesDeCalcularAvisaDeQueCaduca() {
        modelo.setEdadTexto("6");
        modelo.calcular();
        avisos.clear();

        modelo.setEdadTexto("7");

        assertTrue(avisos.contains(BR.validacion));
        assertTrue(avisos.contains(BR.edadHumana));
    }
}