package br.ulbra.fuelsaver;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText edN1, edN2, edN3, edN4, edN5;
    TextView txRes;
    Button btCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //Inicialização
        edN1 = findViewById(R.id.edtN1);
        edN2 = findViewById(R.id.edtN2);
        edN3 = findViewById(R.id.edtN3);
        edN4 = findViewById(R.id.edtN4);
        edN5 = findViewById(R.id.edtN5);
        txRes = findViewById(R.id.txtRes);
        btCalcular = findViewById(R.id.btnCalcular);
        btCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String nome = edN1.getText().toString().trim();
                String placa = edN2.getText().toString().trim();
                String distStr = edN3.getText().toString().trim();
                String consumoStr = edN4.getText().toString().trim();
                String precoStr = edN5.getText().toString().trim();

                //  Validação de possiveis campos vazios
                if (nome.isEmpty() || placa.isEmpty() || distStr.isEmpty()
                        || consumoStr.isEmpty() || precoStr.isEmpty()) {
                    txRes.setText("Preencha todos os campos!");
                    return;
                }

                double distancia = Double.parseDouble(distStr);
                double consumo = Double.parseDouble(consumoStr);
                double preco = Double.parseDouble(precoStr);

                // Validação numero maior que 0
                if (distancia <= 0 || consumo <= 0 || preco <= 0) {
                    txRes.setText("Valores devem ser maiores que zero!");
                    return;
                }

                // Cálculos
                double litros = distancia / consumo;
                double custo = litros * preco;

                // Formatação adequada
                String resultado = "Resultado:\n\n" +
                        "Veículo: " + nome + "\n" +
                        "Placa: " + placa + "\n" +
                        "Distância: " + distancia + " km\n" +
                        "Combustível necessário: " + String.format("%.2f", litros) + " L\n" +
                        "Custo da viagem: R$ " + String.format("%.2f", custo);

                txRes.setText(resultado);
            }
        });
    }
}