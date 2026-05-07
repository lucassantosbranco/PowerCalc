package br.ulbra.powercalc;

import static android.widget.Toast.LENGTH_SHORT;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btn = findViewById(R.id.btnCalcular);

        btn.setOnClickListener(v -> {
            try {
                //pega os valores
                double p = Double.parseDouble(((EditText)findViewById(R.id.edtPotencia)).getText().toString());
                double h = Double.parseDouble(((EditText)findViewById(R.id.edtHoras)).getText().toString());
                double t = Double.parseDouble(((EditText)findViewById(R.id.edtPrecoKwh)).getText().toString());
                //formula
                double ce = (p * h) / 1000;
                double custo = ce * t;

                String r = "Consumo: " + ce + "kWh\nCusto: R$ " + String.format("%.2f", custo);

                ((EditText)findViewById(R.id.txtRes)).setText(r);
            } catch (Exception e) {
                Toast.makeText(this, "Erro nos dados!", LENGTH_SHORT).show();
            }
        });
    }
}