package com.example.alertdialog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private Button btnThoat;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnThoat = findViewById(R.id.btnThoat);

        btnThoat.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                showExitDialog();
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


    private void showExitDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Xac nhan thoat!")
                .setMessage("Ban co muon thoat ung dung")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setCancelable(false)
                .setPositiveButton("Dong y", (dialog, which) -> {
                    finish();
                })
                .setNegativeButton("Khong dong y", ((dialog, which) -> {
                    Toast.makeText(this, "Ban da chon khong dong y", Toast.LENGTH_SHORT).show();
                }))
                .setNeutralButton("Huy",((dialog, which) -> {
                    Toast.makeText(MainActivity.this, "Ban da chon huy", Toast.LENGTH_SHORT).show();
                }));


                AlertDialog alertDialog = builder.create();
                alertDialog.show();
    }
}