package com.example.myapplication;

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



    private EditText num1;
    private EditText num2;
    private TextView resultado;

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
        Button boton1, boton2, boton3, boton4, boton5;

        num1 = findViewById(R.id.a);
        num2 = findViewById(R.id.b);
        resultado = findViewById(R.id.c);

        boton1 = findViewById(R.id.b1);
        boton2 = findViewById(R.id.b2);
        boton3 = findViewById(R.id.b3);
        boton4 = findViewById(R.id.b4);
        boton5 = findViewById(R.id.b5);


        boton1.setOnClickListener(v -> sumar());
        boton2.setOnClickListener(v -> restar());
        boton3.setOnClickListener(v -> mult());
        boton4.setOnClickListener(v -> div());


        boton5.setOnClickListener(v -> limpiarEditTexts());
    }


    private void sumar(){
int numero1 = Integer.parseInt(num1.getText().toString());
int numero2 = Integer.parseInt(num2.getText().toString());
int resultado1 =numero1+numero2;

resultado.setText(String.valueOf(resultado1));

    }
    private void restar(){
        int numero1 = Integer.parseInt(num1.getText().toString());
        int numero2 = Integer.parseInt(num2.getText().toString());

        int resultado1= numero1-numero2;
        resultado.setText((String.valueOf(resultado1)));

    }

    private void mult(){
        int numero1 = Integer.parseInt(num1.getText().toString());
        int numero2 = Integer.parseInt(num2.getText().toString());

        int resultado1= numero1*numero2;
        resultado.setText((String.valueOf(resultado1)));


    }

    private void div(){
        double numero1 = Integer.parseInt(num1.getText().toString());
        double  numero2 = Integer.parseInt(num2.getText().toString());

     double resultado1= numero1/numero2;
        resultado.setText((String.valueOf(resultado1)));


    }
    private void limpiarEditTexts() {
        num1.setText("");
        num2.setText("");
        resultado.setText("");
    }


}




