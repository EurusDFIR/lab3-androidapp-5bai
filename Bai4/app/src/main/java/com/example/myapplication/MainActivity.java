package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edtFarenheit, edtCelsius;
    private Button btnFarenheit, btnCelsius, btnClear;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtFarenheit = findViewById(R.id.edtFahrenheit);
        edtCelsius =findViewById(R.id.edtCelsius);
        btnFarenheit = findViewById(R.id.btnFahrenheit);
        btnCelsius = findViewById(R.id.btnCelsius);
        tvResult = findViewById(R.id.tvResult);
        btnClear = findViewById(R.id.btnClear);
        btnCelsius.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v){
               String Fah_str = edtFarenheit.getText().toString().trim();


               if (Fah_str.isEmpty()){
                   Toast.makeText(MainActivity.this, "Vui long nhap Farenheit", Toast.LENGTH_SHORT).show();
                   return;
               }


               Double Fah_num = Double.parseDouble(Fah_str);


              Double res =  ( Fah_num - 32) * 5/9;
              tvResult.setText(String.valueOf(res));

            }
        });
        btnFarenheit.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {

                String Cel_str = edtCelsius.getText().toString().trim();


                if (Cel_str.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui long nhap Celsius", Toast.LENGTH_SHORT).show();
                }


                Double Cel_num = Double.parseDouble(Cel_str);

                Double res = (Cel_num * 9 / 5) + 32;
                tvResult.setText(String.valueOf(res));
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtCelsius.setText("");
                edtFarenheit.setText("");
                tvResult.setText("");
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}