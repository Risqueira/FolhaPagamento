package br.ulbra.folhapagamento;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView txRes;
    EditText edNome, edSalario, edCriancas;
    RadioGroup rOpcoes;
    RadioButton rHomem, rMulher;
    Button btCalcular, btLimpar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edNome = findViewById(R.id.edtNome);
        edSalario = findViewById(R.id.edtSalario);
        edCriancas = findViewById(R.id.edtCriancas);
        btCalcular = findViewById(R.id.btnCalcular);
        rHomem = findViewById(R.id.rbHomem);
        rMulher = findViewById(R.id.rbMulher);
        txRes = findViewById(R.id.txtRes);
        btLimpar = findViewById(R.id.btnLimpar);

        btCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            try {

                String nome = edNome.getText().toString();
                Double salario = Double.parseDouble(edSalario.getText().toString());
                int criancas = Integer.parseInt(edCriancas.getText().toString());

                if (salario < 0 || criancas < 0) {
                    Toast.makeText(MainActivity.this,
                            "Valores invalidos",
                            Toast.LENGTH_LONG).show();
                }

                double inss = 0;

                if (salario >= 1212) {
                    inss = salario * 0.075;
                } else if (salario >= 1212.01 || salario <= 2437.35) {
                    inss = salario * 0.09;
                } else if (salario >= 2427.36 || salario <= 3641.03) {
                    inss = salario * 0.12;
                } else if (salario >= 3641.04 || salario <= 7087.22) {
                    inss = salario * 0.14;
                }

                double ir = 0;

                if (salario <= 1903.98) {
                    ir = salario;
                } else if (salario >= 1903.99 || salario <= 2826.65) {
                    ir = salario * 0.075;
                } else if (salario >= 2826.66 || salario <= 3751.05) {
                    ir = salario * 0.15;
                } else if (salario >= 3751.06 || salario <= 4664.68) {
                    ir = salario * 0.225;
                }
                double salarioFamilia = 0;

                if (salario <= 1212) {
                    salarioFamilia = criancas * 56.47;
                }

                double salarioLiquido = salario - (inss + ir) + salarioFamilia;
                String tratamento = "";

                if (rHomem.isChecked()) {
                    tratamento = "Sr.";
                } else if (rMulher.isChecked()) {
                    tratamento = "Sra.";
                }

                txRes.setText("Resultado do calculo é:" +
                        "\n"+tratamento + nome + "\nINSS: R$" + String.format("%.2f", inss) +
                        "\nIR: R$" + String.format("%.2f", ir) +
                        "\nSalário Liquido: R$" + String.format("%.2f", salarioLiquido));

            }catch (Exception e){
                if(edNome.getText().toString().isEmpty() ||
                        edSalario.getText().toString().isEmpty() ||
                        edCriancas.getText().toString().isEmpty()){
                    Toast.makeText(MainActivity.this,
                            "Não há como continuar com campos vazios",
                            Toast.LENGTH_LONG).show();
                }
            }
            }

        });

        btLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edNome.setText("");
                edSalario.setText("");
                edCriancas.setText("");
                txRes.setText("");

                rHomem.setChecked(false);
                rMulher.setChecked(false);
            }
        });

    }
}