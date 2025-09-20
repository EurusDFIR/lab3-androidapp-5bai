package com.example.bai3;

import android.app.AlertDialog;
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
    TextView tvResult;
    EditText edtSoA, edtSoB;
    Button btnTong, btnHieu, btnTich, btnThuong, btnUoc, btnThoat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);
        edtSoA = findViewById(R.id.edtSoA);
        edtSoB = findViewById(R.id.edtSoB);
        btnTong = findViewById(R.id.btnTong);
        btnHieu = findViewById(R.id.btnHieu);
        btnTich = findViewById(R.id.btnTich);
        btnThuong = findViewById(R.id.btnThuong);
        btnUoc   = findViewById(R.id.btnUoc);
        btnThoat = findViewById(R.id.btnThoat);


        btnTong.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                onTong(v);
            }
        });
        btnHieu.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                onHieu(v);
            }
        });
        btnTich.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                onTich(v);
            }
        });
        btnThuong.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                onThuong(v);
            }
        });

        btnUoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onUoc(v);
            }
        });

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

    private void showExitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận thoát")
                .setMessage("Bạn có muốn thoát ứng dụng không?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setCancelable(false)
                .setPositiveButton("Đồng ý", (d, w) -> finish())
                .setNegativeButton("Không đồng ý",
                        (d, w) -> Toast.makeText(this, "Bạn đã chọn Không đồng ý", Toast.LENGTH_SHORT).show())
                .setNeutralButton("Hủy",
                        (d, w) -> Toast.makeText(this, "Bạn đã chọn Hủy", Toast.LENGTH_SHORT).show())
                .show();
    }


    public Integer getInt(EditText field, String name){
        String s= field.getText().toString().trim();
        if(s.isEmpty()){
            Toast.makeText(MainActivity.this, "So khong duoc de trong", Toast.LENGTH_SHORT).show();
            return null;
        }
        try{
            return Integer.parseInt(s);
        }catch (NumberFormatException  e ){
            Toast.makeText(MainActivity.this, name + "Khong hop le", Toast.LENGTH_SHORT).show();
        return null;
        }


    }
    public void onTong(View v){
        Integer a = getInt(edtSoA, "A"); if (a==null) return;
        Integer b = getInt(edtSoB, "B"); if (b==null) return;
        show("Cong", String.valueOf(a+b));

    }
    
    public void onHieu(View v){
        Integer a = getInt(edtSoA, "A"); if (a==null) return;
        Integer b = getInt(edtSoB, "B"); if (b==null) return;
        show("Tru", String.valueOf(a-b));
    }

    public void onTich(View v){
        Integer a = getInt(edtSoA, "A"); if(a==null) return;
        Integer b = getInt(edtSoB, "B"); if(b==null) return;
        show("Tich",String.valueOf(a*b));
    }

    public void onThuong(View v){
        Integer a = getInt(edtSoA, "A"); if (a==null) return;
        Integer b = getInt(edtSoB, "B"); if (b==null) return;
        if (b==0){
            Toast.makeText(MainActivity.this, "So phai khac 0", Toast.LENGTH_SHORT).show();
            return;
        }
        show("Thuong", String.valueOf(a/b));
    }

    public void onUoc(View v){
        Integer a = getInt(edtSoA, "A"); if (a==null) return;
        Integer b = getInt(edtSoB, "B"); if(b==null) return;
        Integer t = 0;
        if (a==0) return ;
        if (b==0) return ;
        while(b!=0){
            t = b;
            b = a%b;
            a = t;

        }
        show("Uoc chung lon nhat", String.valueOf(a));


    }

    public void show(String label, String value){
        tvResult.setText("Ket qua: (" + label + "): " + value);
    }



}