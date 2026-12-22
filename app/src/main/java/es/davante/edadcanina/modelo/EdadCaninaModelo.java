package es.davante.edadcanina.modelo;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import es.davante.edadcanina.BR;

/**
 * Guarda los datos de la app, sabe validar y calcular, y avisa a la vista
 * cuando algo cambia. Hereda de BaseObservable, que es quien sabe avisar.
 * No importa nada de android.* (solo androidx.databinding) ni contiene textos.
 */
public class EdadCaninaModelo extends BaseObservable {

    // Las reglas viven aquí: si cambian, solo se toca este fichero.
    public static final int FACTOR_CANINO = 7;
    public static final int EDAD_MINIMA = 1;
    public static final int EDAD_MAXIMA = 30; // ningún perro supera esta edad

    private String edadTexto = "";
    private int edadHumana = 0;
    private Validacion validacion = Validacion.SIN_CALCULAR;

    // @Bindable crea un identificador en BR para que la vista pueda leer
    // esta propiedad y enterarse cuando cambia.
    @Bindable
    public String getEdadTexto() {
        return edadTexto;
    }

    /**
     * Regla de negocio: si el texto cambia, el resultado anterior ya no vale.
     * Está en el setter para que no se pueda cambiar el texto sin que caduque.
     */
    public void setEdadTexto(String nuevoTexto) {
        // Un null se trata como texto vacío para evitar fallos más adelante.
        String texto = (nuevoTexto == null) ? "" : nuevoTexto;
        // Si no ha cambiado de verdad, no se avisa. Así se corta el bucle del
        // enlace bidireccional: la vista escribe, el modelo avisa, la vista
        // volvería a escribir... y aquí se para.
        if (edadTexto.equals(texto)) {
            return;
        }
        edadTexto = texto;
        notifyPropertyChanged(BR.edadTexto);

        // El resultado anterior caduca.
        setEdadHumana(0);
        setValidacion(Validacion.SIN_CALCULAR);
    }

    @Bindable
    public int getEdadHumana() {
        return edadHumana;
    }

    // Privado: solo el modelo puede cambiar el resultado, así nadie
    // puede dejar un resultado que no corresponda con el texto.
    private void setEdadHumana(int nuevaEdad) {
        if (edadHumana == nuevaEdad) {
            return;
        }
        edadHumana = nuevaEdad;
        notifyPropertyChanged(BR.edadHumana);
    }

    @Bindable
    public Validacion getValidacion() {
        return validacion;
    }

    private void setValidacion(Validacion nueva) {
        if (validacion == nueva) {
            return;
        }
        validacion = nueva;
        notifyPropertyChanged(BR.validacion);
    }

    /**
     * Valida el texto y, si es correcto, calcula la edad humana.
     * Devuelve qué ha pasado, pero no escribe mensajes.
     */
    public Validacion calcular() {
        String texto = edadTexto.trim();

        if (texto.isEmpty()) {
            return resultado(Validacion.VACIO, 0);
        }

        int edad;
        try {
            edad = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return resultado(Validacion.NO_NUMERO, 0);
        }

        if (edad < EDAD_MINIMA || edad > EDAD_MAXIMA) {
            return resultado(Validacion.FUERA_DE_RANGO, 0);
        }

        return resultado(Validacion.OK, edad * FACTOR_CANINO);
    }

    /**
     * Vuelve al estado inicial: sin texto, sin resultado y sin error.
     * Es una regla del modelo (no del controlador), porque es el modelo
     * quien sabe qué significa "estar limpio".
     */
    public void limpiar() {
        setEdadTexto("");
        // Si el texto ya estaba vacío, setEdadTexto no hace nada, pero puede
        // quedar un error (VACIO) de un cálculo anterior: se borra aquí.
        setEdadHumana(0);
        setValidacion(Validacion.SIN_CALCULAR);
    }

    // Un único sitio donde se guarda el resultado, para no olvidar ningún campo.
    private Validacion resultado(Validacion nueva, int edadHumanaNueva) {
        setEdadHumana(edadHumanaNueva);
        setValidacion(nueva);
        return nueva;
    }
}