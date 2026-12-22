package es.davante.edadcanina.modelo;

/**
 * Los resultados posibles de calcular. El modelo devuelve esto y no un texto,
 * porque los textos dependen de Android (getString) y del idioma, y el modelo
 * no debe saber nada de eso.
 */
public enum Validacion {
    SIN_CALCULAR, // todavía no se ha pulsado Calcular, o el texto ha cambiado
    OK,
    VACIO,
    NO_NUMERO,
    FUERA_DE_RANGO
}