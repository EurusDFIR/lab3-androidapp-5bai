package com.example.bai9;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etIdNumber, etAdditionalInfo;
    private RadioGroup rgEducation;
    private CheckBox cbReading, cbBooks, cbCoding;
    private Button btnSubmit;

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

        // Initialize views
        initViews();

        // Set click listener for submit button
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndSubmit();
            }
        });
    }

    private void initViews() {
        etName = findViewById(R.id.etName);
        etIdNumber = findViewById(R.id.etIdNumber);
        etAdditionalInfo = findViewById(R.id.etAdditionalInfo);
        rgEducation = findViewById(R.id.rgEducation);
        cbReading = findViewById(R.id.cbReading);
        cbBooks = findViewById(R.id.cbBooks);
        cbCoding = findViewById(R.id.cbCoding);
        btnSubmit = findViewById(R.id.btnSubmit);
    }

    private void validateAndSubmit() {
        String name = etName.getText().toString().trim();
        String idNumber = etIdNumber.getText().toString().trim();
        String additionalInfo = etAdditionalInfo.getText().toString().trim();

        // Validate name
        if (name.isEmpty()) {
            showToast("Tên người không được để trống");
            etName.requestFocus();
            return;
        }
        if (name.length() < 3) {
            showToast("Tên phải có ít nhất 3 ký tự");
            etName.requestFocus();
            return;
        }

        // Validate ID number
        if (idNumber.isEmpty()) {
            showToast("CMND không được để trống");
            etIdNumber.requestFocus();
            return;
        }
        if (idNumber.length() != 9) {
            showToast("CMND phải có đúng 9 chữ số");
            etIdNumber.requestFocus();
            return;
        }
        if (!idNumber.matches("\\d+")) {
            showToast("CMND chỉ được nhập số");
            etIdNumber.requestFocus();
            return;
        }

        // Get selected education level
        String education = "";
        int selectedEducationId = rgEducation.getCheckedRadioButtonId();
        if (selectedEducationId == R.id.rbHighSchool) {
            education = "Trung cấp";
        } else if (selectedEducationId == R.id.rbCollege) {
            education = "Cao đẳng";
        } else if (selectedEducationId == R.id.rbUniversity) {
            education = "Đại học";
        }

        // Validate hobbies - at least one must be selected
        StringBuilder hobbies = new StringBuilder();
        boolean hasHobby = false;

        if (cbReading.isChecked()) {
            hobbies.append("Đọc báo");
            hasHobby = true;
        }
        if (cbBooks.isChecked()) {
            if (hasHobby) hobbies.append(", ");
            hobbies.append("Đọc sách");
            hasHobby = true;
        }
        if (cbCoding.isChecked()) {
            if (hasHobby) hobbies.append(", ");
            hobbies.append("Đọc coding");
            hasHobby = true;
        }

        if (!hasHobby) {
            showToast("Phải chọn ít nhất 1 sở thích");
            return;
        }

        // Display information in AlertDialog
        showPersonalInfo(name, idNumber, education, hobbies.toString(), additionalInfo);
    }

    private void showPersonalInfo(String name, String idNumber, String education, String hobbies, String additionalInfo) {
        StringBuilder info = new StringBuilder();
        info.append(name).append("\n");
        info.append(idNumber).append("\n");
        info.append(education).append("\n");
        info.append(hobbies).append("\n");
        if (!additionalInfo.isEmpty()) {
            info.append("Thông tin bổ sung:\n").append(additionalInfo);
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Thông tin cá nhân")
                .setMessage(info.toString())
                .setPositiveButton("Đóng", null)
                .show();
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}