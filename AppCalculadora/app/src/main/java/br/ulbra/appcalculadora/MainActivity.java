package br.ulbra.appcalculadora;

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

    EditText txtValor1, txtValor2;
    Button btnSomar, btnSubtrair, btnDividir, btnMultiplicar;
    TextView txtResp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txtValor1 = findViewById(R.id.edtValor1);
        txtValor2 = findViewById(R.id.edtValor2);
        btnSomar = findViewById(R.id.btnSomar);
        btnSubtrair = findViewById(R.id.btnSubtrair);
        btnDividir = findViewById(R.id.btnDividir);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        txtResp = findViewById(R.id.txtResposta);

        btnSomar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double v1, v2, soma;
                v1 = Double.parseDouble(txtValor1.getText().toString());
                v2 = Double.parseDouble(txtValor2.getText().toString());
                soma = v1 + v2;


                txtResp.setText("A soma é: " + soma);
            }
        });

        btnSubtrair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double v1, v2, subtrair;
                v1 = Double.parseDouble(txtValor1.getText().toString());
                v2 = Double.parseDouble(txtValor2.getText().toString());
                subtrair = v1 - v2 ;


                txtResp.setText("A soma é: " + subtrair);
            }
        });

        btnDividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double v1, v2, dividir;
                v1 = Double.parseDouble(txtValor1.getText().toString());
                v2 = Double.parseDouble(txtValor2.getText().toString());
                if (v2 != 0) {
                    dividir = v1 / v2;
                } else {
                    dividir = Double.NaN;
                }


                txtResp.setText("A soma é: " + dividir);
            }
        });

        btnMultiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double v1, v2, multiplicar;
                v1 = Double.parseDouble(txtValor1.getText().toString());
                v2 = Double.parseDouble(txtValor2.getText().toString());
                multiplicar = v1 * v2;


                txtResp.setText("A soma é: " + multiplicar);
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
