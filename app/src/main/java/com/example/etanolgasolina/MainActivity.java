package com.example.etanolgasolina;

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

    TextView txtResultado;
    EditText edtGasolina;
    EditText edtEtanol;
    Button btnCalcular;
    Button btnLimpar;

    //variaveis
    double precoGasolina; //num fracao
    double precoEtanol; //num fracao
    double resultado; //num fracao

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtResultado = findViewById(R.id.txtResultado);
        edtGasolina = findViewById(R.id.edtGasolina);
        edtEtanol = findViewById(R.id.edtEtanol);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpar = findViewById(R.id.btnLimpar);

        // acao do botao calcular
        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // pegar o valor que o usuario digitou
                // é preciso converter a variavel string para double
                precoGasolina = Double.parseDouble(edtGasolina.getText().toString());
                precoEtanol = Double.parseDouble(edtEtanol.getText().toString());

                // formula
                resultado = precoEtanol / precoGasolina;

                if(resultado <= 0.7){
                    txtResultado.setText("Melhor abastecer com: Etanol");
                }
                else{
                    txtResultado.setText("Melhor abastecer com: Gasolina");
                }
            }
        });

        // acao do botao limpar
        btnLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // tirar o resultado
                txtResultado.setText("Melhor abastecer com: ");
                //limpar os campos
                edtGasolina.setText("");
                edtEtanol.setText("");
            }
        });
    }
}