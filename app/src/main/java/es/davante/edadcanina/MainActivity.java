package es.davante.edadcanina;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import es.davante.edadcanina.databinding.ActivityMainBinding;
import es.davante.edadcanina.modelo.EdadCaninaModelo;
import es.davante.edadcanina.modelo.Validacion;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private EdadCaninaModelo modelo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        modelo = new EdadCaninaModelo();

        // Entrega el modelo a la vista: el método se llama como la <variable> del XML.
        binding.setModelo(modelo);

        binding.btnCalc.setOnClickListener(view -> calcularEdad());
    }

    // Ya no se lee el EditText ni se escribe el resultado: el enlace lo hace solo.
    // Solo se pide al modelo que calcule. El error, de momento, se sigue
    // pintando a mano (se cambiará en el paso 5).
    private void calcularEdad() {
        Validacion resultado = modelo.calcular();

        switch (resultado) {
            case OK:
                binding.ageInput.setError(null);
                break;
            case VACIO:
                mostrarError(getString(R.string.error_vacio));
                break;
            case NO_NUMERO:
                mostrarError(getString(R.string.error_no_numero));
                break;
            case FUERA_DE_RANGO:
                mostrarError(getString(R.string.error_rango,
                        EdadCaninaModelo.EDAD_MINIMA, EdadCaninaModelo.EDAD_MAXIMA));
                break;
            default:
                break;
        }
    }

    private void mostrarError(String mensaje) {
        binding.ageInput.setError(mensaje);
        binding.ageInput.requestFocus();
    }
}