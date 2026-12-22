package es.davante.edadcanina;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import es.davante.edadcanina.databinding.ActivityMainBinding;
import es.davante.edadcanina.modelo.EdadCaninaModelo;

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

        // Solo se pide al modelo que calcule. El resultado y el error los pinta
        // la vista sola, porque están enlazados al modelo en el XML.
        binding.btnCalc.setOnClickListener(view -> modelo.calcular());
    }
}