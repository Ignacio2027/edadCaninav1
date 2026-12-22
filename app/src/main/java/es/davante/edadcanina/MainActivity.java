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

        binding.btnCalc.setOnClickListener(view -> calcularEdad());
    }

    // La Activity ya no decide nada: pasa el texto al modelo, le pide calcular
    // y, según lo que conteste, pinta el resultado o el error.
    private void calcularEdad() {
        modelo.setEdadTexto(binding.ageInput.getText().toString());
        Validacion resultado = modelo.calcular();

        switch (resultado) {
            case OK:
                binding.ageInput.setError(null);
                binding.resultText.setText(
                        getString(R.string.tu_edad_format, modelo.getEdadHumana()));
                break;
            case VACIO:
                mostrarError(getString(R.string.error_vacio));
                break;
            default:
                break;
        }
    }

    private void mostrarError(String mensaje) {
        binding.ageInput.setError(mensaje);
        binding.ageInput.requestFocus();
        binding.resultText.setText("");
    }
}