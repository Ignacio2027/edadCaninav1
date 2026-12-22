package es.davante.edadcanina;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import es.davante.edadcanina.controlador.EdadCaninaControlador;
import es.davante.edadcanina.databinding.ActivityMainBinding;
import es.davante.edadcanina.modelo.EdadCaninaModelo;
import es.davante.edadcanina.modelo.Validacion;

public class MainActivity extends AppCompatActivity {

    // Claves del Bundle como constantes: así no se pueden escribir mal
    // de forma distinta al guardar y al restaurar.
    private static final String CLAVE_TEXTO = "edad_texto";
    private static final String CLAVE_CALCULADO = "calculado";

    private ActivityMainBinding binding;
    private EdadCaninaModelo modelo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        // La Activity solo crea las piezas y las conecta.
        modelo = new EdadCaninaModelo();

        // Se restaura ANTES de entregar el modelo al binding, para que la vista
        // se pinte ya con los datos recuperados y no haya un parpadeo en blanco.
        if (savedInstanceState != null) {
            modelo.setEdadTexto(savedInstanceState.getString(CLAVE_TEXTO, ""));
            // No se guarda el resultado ni el error: el cálculo da siempre lo
            // mismo para la misma entrada, así que basta con volver a calcular.
            if (savedInstanceState.getBoolean(CLAVE_CALCULADO, false)) {
                modelo.calcular();
            }
        }

        EdadCaninaControlador controlador = new EdadCaninaControlador(modelo);

        // Los métodos se llaman como las <variable> del XML.
        binding.setModelo(modelo);
        binding.setControlador(controlador);
    }

    // Android llama a este método justo antes de destruir la Activity
    // (al girar la pantalla o cambiar a modo oscuro). Se guarda lo mínimo:
    // el texto escrito y si ya se había calculado.
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(CLAVE_TEXTO, modelo.getEdadTexto());
        outState.putBoolean(CLAVE_CALCULADO,
                modelo.getValidacion() != Validacion.SIN_CALCULAR);
    }
}