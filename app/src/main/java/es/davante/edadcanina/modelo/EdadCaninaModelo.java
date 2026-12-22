package es.davante.edadcanina.modelo;

/**
 * Guarda los datos de la app y sabe validar y calcular.
 * No importa nada de android.* ni contiene textos para el usuario.
 */
public class EdadCaninaModelo {

    // Las reglas viven aquí: si cambian, solo se toca este fichero.
    public static final int FACTOR_CANINO = 7;
    public static final int EDAD_MINIMA = 1;
    public static final int EDAD_MAXIMA = 30; // ningún perro supera esta edad

    private String edadTexto = "";
    private int edadHumana = 0;
    private Validacion validacion = Validacion.SIN_CALCULAR;

    public String getEdadTexto() {
        return edadTexto;
    }

    public int getEdadHumana() {
        return edadHumana;
    }

    public Validacion getValidacion() {
        return validacion;
    }

    /**
     * Regla de negocio: si el texto cambia, el resultado anterior ya no vale.
     * Está en el setter para que no se pueda cambiar el texto sin que caduque.
     */
    public void setEdadTexto(String nuevoTexto) {
        // Un null se trata como texto vacío para evitar fallos más adelante.
        String texto = (nuevoTexto == null) ? "" : nuevoTexto;
        // Si no ha cambiado de verdad, no se toca nada ni se borra el resultado.
        if (edadTexto.equals(texto)) {
            return;
        }
        edadTexto = texto;
        edadHumana = 0;
        validacion = Validacion.SIN_CALCULAR;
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

    // Un único sitio donde se guarda el resultado, para no olvidar ningún campo.
    private Validacion resultado(Validacion nueva, int edadHumanaNueva) {
        validacion = nueva;
        edadHumana = edadHumanaNueva;
        return nueva;
    }
}