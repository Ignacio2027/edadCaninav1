package es.davante.edadcanina.vista;

import android.content.Context;
import android.widget.EditText;

import androidx.databinding.BindingAdapter;

import es.davante.edadcanina.R;
import es.davante.edadcanina.modelo.EdadCaninaModelo;
import es.davante.edadcanina.modelo.Validacion;

/**
 * Atributos propios para el XML. Van en el paquete vista porque trabajan
 * con vistas de Android (EditText) y con recursos (textos). El modelo no
 * puede saber nada de eso.
 */
public class AdaptadoresVista {

    // Crea el atributo app:errorValidacion. Tiene que ser public static y el
    // primer parámetro es la vista; el segundo, el valor que se le pasa en el XML.
    @BindingAdapter("errorValidacion")
    public static void pintarError(EditText campo, Validacion validacion) {
        // El Context para getString se saca de la propia vista.
        Context contexto = campo.getContext();
        String mensaje = null;

        if (validacion != null) {
            switch (validacion) {
                case VACIO:
                    mensaje = contexto.getString(R.string.error_vacio);
                    break;
                case NO_NUMERO:
                    mensaje = contexto.getString(R.string.error_no_numero);
                    break;
                case FUERA_DE_RANGO:
                    mensaje = contexto.getString(R.string.error_rango,
                            EdadCaninaModelo.EDAD_MINIMA, EdadCaninaModelo.EDAD_MAXIMA);
                    break;
                default:
                    // OK y SIN_CALCULAR: no hay error que enseñar.
                    break;
            }
        }

        // Con mensaje null el error se quita.
        campo.setError(mensaje);
        // Si hay error, el cursor va al campo para que el usuario lo corrija.
        if (mensaje != null) {
            campo.requestFocus();
        }
    }
}